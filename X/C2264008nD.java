package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2264008nD extends LinearLayout {
    public final C836090WkG a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final List<InterfaceC2264108nE> e;
    public final InterfaceC2264108nE f;

    private final C834640Whv getMusicStickerV1() {
        return (C834640Whv) this.b.getValue();
    }

    private final C834650Whw getMusicStickerV2() {
        return (C834650Whw) this.c.getValue();
    }

    private final C834660Whx getMusicStickerV3() {
        return (C834660Whx) this.d.getValue();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mu.MusicStickerCoreView", "com_ss_android_ugc_aweme_sticker_music_MusicStickerCoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupTipsView(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setGravity(17);
        textView.setText(getContext().getString(R.string.__res_0x7f1160c6));
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setShadowLayer(8.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        textView.setElevation(UIUtils.dip2Px(6.0f));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.08nE] */
    public C2264008nD(Context context, C836090WkG c836090WkG) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = null;
        this.a = c836090WkG;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 656));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 657));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 658));
        List<InterfaceC2264108nE> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2264108nE[]{getMusicStickerV1(), getMusicStickerV2(), getMusicStickerV3()});
        this.e = listListOf;
        Iterator it = listListOf.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC2264108nE interfaceC2264108nE = (InterfaceC2264108nE) next;
            C836090WkG c836090WkG2 = this.a;
            if (c836090WkG2 != null && interfaceC2264108nE.getStyleType() == c836090WkG2.LIZ) {
                obj = next;
                break;
            }
        }
        C834640Whv c834640Whv = (InterfaceC2264108nE) obj;
        C834640Whv musicStickerV1 = c834640Whv == 0 ? getMusicStickerV1() : c834640Whv;
        this.f = musicStickerV1;
        setOrientation(1);
        setGravity(1);
        Intrinsics.checkNotNull(musicStickerV1, "null cannot be cast to non-null type android.view.View");
        addView(musicStickerV1, new ViewGroup.MarginLayoutParams(-2, -2));
        C836090WkG c836090WkG3 = this.a;
        if (c836090WkG3 != null) {
            musicStickerV1.setMusic(c836090WkG3);
        }
    }
}
