package com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer;

import X.C1604150rjm;
import X.C1604560rkR;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class Mp4EnhancedEnterPlayer$playAnim$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ C1604150rjm $animParams;
    public final /* synthetic */ BaseEnterUserMessage $msg;
    public final /* synthetic */ ViewGroup $parentView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mp4EnhancedEnterPlayer$playAnim$1(C1604150rjm c1604150rjm, ViewGroup viewGroup, BaseEnterUserMessage baseEnterUserMessage) {
        super(0, Intrinsics.Kotlin.class, "onClick", "playAnim$onClick(Lcom/bytedance/android/livesdk/interactivity/enteranim/controller/v2/biz/animplayer/AnimPlayer$AnimParams;Landroid/view/ViewGroup;Lcom/bytedance/android/livesdk/interactivity/api/enteranim/model/BaseEnterUserMessage;)V", 0);
        this.$animParams = c1604150rjm;
        this.$parentView = viewGroup;
        this.$msg = baseEnterUserMessage;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C1604150rjm c1604150rjm = this.$animParams;
        ViewGroup viewGroup = this.$parentView;
        BaseEnterUserMessage baseEnterUserMessage = this.$msg;
        View.OnClickListener onClickListener = c1604150rjm.LIZJ;
        if (onClickListener != null) {
            onClickListener.onClick(viewGroup);
        }
        C1604560rkR.LJFF(baseEnterUserMessage);
    }
}
