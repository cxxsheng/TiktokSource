package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C827070WPu extends BaseSideBarCellComponent {
    public List<C827060WPt<C829490WZc>> p;
    public InterfaceC828980WXd<C829490WZc> q;
    public C829490WZc r;
    public boolean s;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public boolean LJIJJ() {
        return !this.a.LJ.isEmpty();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C827070WPu(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.s = false;
        Object obj = this.q;
        if (obj != null) {
            if (!(obj instanceof View)) {
                return null;
            }
            return (View) obj;
        }
        String string = bundle.getString("module_ui_type", "");
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXdCreateTemplateCellView = homeSideBarServiceProxy.createTemplateCellView(string, this.a);
        this.q = interfaceC828980WXdCreateTemplateCellView;
        if (!(interfaceC828980WXdCreateTemplateCellView instanceof View)) {
            return null;
        }
        return (View) interfaceC828980WXdCreateTemplateCellView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public View LJJIJ(ViewGroup viewGroup, Bundle bundle, Map<String, ? extends Object> map) {
        View view;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.s = true;
        String string = bundle.getString("module_ui_type", "");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("module_support_tabs");
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        InterfaceC828980WXd interfaceC828980WXdCreateTemplateCellView = homeSideBarServiceProxy.createTemplateCellView(string, this.a);
        if (this.p == null) {
            this.p = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (stringArrayList != null) {
            arrayList.addAll(stringArrayList);
        }
        List<C827060WPt<C829490WZc>> list = this.p;
        if (list != null) {
            if (interfaceC828980WXdCreateTemplateCellView instanceof View) {
                view = (View) interfaceC828980WXdCreateTemplateCellView;
            } else {
                view = null;
            }
            list.add(new C827060WPt<>(arrayList, string, view, map, interfaceC828980WXdCreateTemplateCellView));
        }
        if (!(interfaceC828980WXdCreateTemplateCellView instanceof View)) {
            return null;
        }
        return (View) interfaceC828980WXdCreateTemplateCellView;
    }
}
