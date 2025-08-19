package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker;
import com.ss.android.ugc.aweme.tools.infini.im.IMShootTogetherMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS30S0200100_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0QlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683860QlJ extends FlowControlUIEditor {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f2040m = true;
    public final CreationData a;
    public final String b;
    public final View c;
    public final FrameLayout d;
    public final View e;
    public final DuxImageView f;
    public final DuxTextView g;
    public Boolean h;
    public Function0<? extends Object> i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final CreationData getCreationData() {
        return this.a;
    }

    private final C0GU1 getEffectPlatform() {
        return (C0GU1) this.l.getValue();
    }

    private final ShootTogetherEntryData getEntryData() {
        return (ShootTogetherEntryData) this.k.getValue();
    }

    private final String getImagePath() {
        return (String) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        C1373670lk2.LIZLLL(this.e, new ALambdaS847S0100000_16(this, 1043));
        return new View(getContext());
    }

    public final String getPhotoPath() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String draftDirFilePath;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.a.getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null) {
            return draftDirFilePath;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextOnClickListener(Function0<? extends Object> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.ImShootTogetherControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_im_flow_ImShootTogetherControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C683860QlJ(CreationData creationData, Context context) {
        String str;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = creationData;
        this.b = "重新拍摄";
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1042));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1041));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(783));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2df8, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h5x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_v_res_0x7f0a786e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_w_res_0x7f0a786f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.d = frameLayout;
        addView(viewInflate, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(context)));
        frameLayout.setPadding(0, 0, 0, 0);
        if (getEntryData().getActionType() == 2) {
            str = "参与合照";
        } else {
            str = "发起合照";
        }
        duxTextView.setText(str);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if ((layoutParams instanceof FrameLayout.LayoutParams) && layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = C1098904Bk.LIZ(126.0f);
            layoutParams2.height = C1098904Bk.LIZ(44.0f);
            layoutParams2.gravity = 85;
            layoutParams2.setMarginEnd(C1098904Bk.LIZ(16.0f));
            layoutParams2.bottomMargin = C1098904Bk.LIZIZ(6);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        f2040m = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Starting the first face detection: ");
        sb.append(getImagePath());
        IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb));
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        Effect effect = IMShootTogetherChecker.LIZ;
        IMShootTogetherChecker.LIZIZ(getImagePath(), "ImShootTogetherControlUIEditorView", new ALambdaS541S0200000_16(this, longRef, 111), new ALambdaS30S0200100_16(this, jCurrentTimeMillis, longRef, 4));
    }

    public final void LIZ(C698970RNc c698970RNc, long j, long j2) {
        boolean z;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("First face detection results: ");
        if (c698970RNc.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" : ");
        sb.append(j);
        IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb));
        ShootTogetherEntryData entryData = getEntryData();
        if (IMShootTogetherChecker.LIZLLL().getExp() == 0) {
            i = 0;
        } else {
            i = 1;
        }
        IMShootTogetherMob.LIZJ(entryData, c698970RNc, "enter_edit_page", j, j2, i);
        if (c698970RNc.LIZ == 1) {
            this.h = Boolean.TRUE;
            return;
        }
        this.h = Boolean.FALSE;
        this.c.setVisibility(0);
        this.g.setText(this.b);
        this.f.setVisibility(8);
        this.e.setBackgroundResource(R.drawable.__res_0x7f080553);
    }
}
