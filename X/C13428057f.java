package X;

import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateTagStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.057f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C13428057f extends C05L9 {
    public final List<PoiTagRateTagStruct> LIZJ;
    public final Map<View, PoiTagRateTagStruct> LIZLLL;
    public Function0<Unit> LJ;

    @Override // X.C05L9
    public int LIZ() {
        return this.LIZJ.size();
    }

    public final List<Long> LIZJ() {
        Map<View, PoiTagRateTagStruct> map = this.LIZLLL;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value != null) {
                arrayList.add(value);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((PoiTagRateTagStruct) it2.next()).getId()));
        }
        return arrayList2;
    }

    public C13428057f(List<PoiTagRateTagStruct> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZJ = dataList;
        this.LIZLLL = new LinkedHashMap();
    }

    @Override // X.C05L9
    public View LIZIZ(int i) throws Throwable {
        Context context = this.LIZ;
        ViewGroup viewGroup = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup2 = this.LIZIZ;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d291f, viewGroup, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui);
        if (textView != null) {
            textView.setText(this.LIZJ.get(i).getText());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui), new ACListenerS1S0201000_2(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, 43));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
