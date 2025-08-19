package X;

import Y.ACListenerS57S0100000_20;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842410WuS extends C842420WuT<C844370Wxc> {
    public final ViewModelLazy c;

    public C842410WuS() {
        super(R.layout.__res_0x7f0d06ac);
        this.c = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), AFLambdaS318S0000000_20.get$arr$(83), 0);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object item, int i, List list) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        C844120WxD.LJIIIIZZ("dy_class", "show", getRootViewModel().Zk1());
        C844120WxD.LJ("show", getRootViewModel().Zk1());
        ACListenerS57S0100000_20 aCListenerS57S0100000_20 = new ACListenerS57S0100000_20(this, 46);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dtn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aCListenerS57S0100000_20);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, aCListenerS57S0100000_20);
    }
}
