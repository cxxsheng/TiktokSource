package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1706310uOY implements InterfaceC1702180uHt {
    public final View a;
    public final List<AbstractC1706290uOW> b;

    @Override // X.InterfaceC1702180uHt
    public final void LIZ() {
        Iterator<AbstractC1706290uOW> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC1702180uHt
    public void LIZIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Iterator<AbstractC1706290uOW> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(msg);
        }
    }

    public C1706310uOY(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InjectionAware injectionAwareClosestInjectionAware = RipsDslKt.closestInjectionAware(context, RipsScene.ChatRoom);
        if (injectionAwareClosestInjectionAware != null) {
            arrayList.addAll(LIZJ(injectionAwareClosestInjectionAware, itemView));
        }
    }

    public List<AbstractC1706290uOW> LIZJ(InjectionAware injectionAware, View itemView) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1706290uOW[]{new C1706320uOZ(itemView, injectionAware), new AIGuidanceComponent(itemView, injectionAware), new C1706420uOj(itemView, injectionAware)});
    }
}
