package X;

import Y.ACListenerS50S0100000_13;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554750LiY extends RecyclerView.ViewHolder {
    public final Fragment a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C554750LiY(Fragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 619));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 219));
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0LiX
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                String uid;
                User user;
                Intrinsics.checkNotNullParameter(v, "v");
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                C10P5 c10p5 = ((C554990Liw) this.a.b.getValue()).d;
                if (c10p5 != null && (user = c10p5.LIZIZ) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilder.appendParam("author_id", uid);
                eventMapBuilder.appendParam("enter_from", ((C554990Liw) this.a.b.getValue()).getEventType());
                eventMapBuilder.appendParam("tab_name", "compilation");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_more_item_btn_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mix.profile.CompilationTabCardFooterVH", "com.ss.android.ugc.aweme.mix.profile.CompilationTabCardFooterVH$2", "onViewAttachedToWindow", "(Landroid/view/View;)V", "0");
            }
        });
    }
}
