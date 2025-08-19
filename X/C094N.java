package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.094N, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C094N extends LandscapeFragmentBasePresenter {
    public int u;

    public abstract boolean LLLIILIL();

    public abstract void LLLIL();

    public abstract void LLLILZ();

    public abstract int LLLILZJ();

    public final void LLLIZZ() {
        LLLJ("视频加载中");
        LLJZIJLIL().f1300X.setValue(TuplesKt.to(Integer.valueOf(LLLILZJ()), Boolean.TRUE));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C094N(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLLJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxToastV2.INSTANCE.LJFF(getQContext().activity(), new DuxToastContent.DuxToastTextContent(text), null, new DuxToastCenterLocation(0, this.u), 3000, true, false, false);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        Pair<Integer, Boolean> value;
        if (!z && (value = LLJZIJLIL().f1300X.getValue()) != null && value.getFirst().intValue() == LLLILZJ() && value.getSecond().booleanValue()) {
            LLJZIJLIL().f1300X.setValue(TuplesKt.to(Integer.valueOf(LLLILZJ()), Boolean.FALSE));
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLJZ().V0.observe(getQContext().lifecycleOwner(), new C059Q(new ALambdaS888S0100000_4(this, 333)), true);
        this.u = -((int) ((C2297808sf.LIZIZ(getQContext().activity()).LIZIZ * 67.5f) / 375.0f));
        if (!LLLIILIL()) {
            View viewViewNullable = getQuery().viewNullable();
            if (viewViewNullable != null) {
                viewViewNullable.setAlpha(0.34f);
            }
            View viewViewNullable2 = getQuery().viewNullable();
            if (viewViewNullable2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable2, new ACListenerS16S0200000_2(viewViewNullable2, this, 744));
                return;
            }
            return;
        }
        if (LLJZ().xl1()) {
            LLJZ().S.observe(getQContext().lifecycleOwner(), new C059Q(new ALambdaS888S0100000_4(this, 334)));
        } else {
            LLL().b.observe(getQContext().lifecycleOwner(), new C059Q(new ALambdaS888S0100000_4(this, 335)));
        }
        View viewViewNullable3 = getQuery().viewNullable();
        if (viewViewNullable3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable3, new ACListenerS18S0200000_4(viewViewNullable3, this, 216));
        }
        final View viewViewNullable4 = getQuery().viewNullable();
        if (viewViewNullable4 != null) {
            final float f = 0.9f;
            final long j = 150;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewViewNullable4, new View.OnTouchListener() { // from class: X.03yi
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            viewViewNullable4.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new C1383480lzr()).setDuration(j).start();
                        }
                    } else {
                        viewViewNullable4.animate().scaleX(f).scaleY(f).setInterpolator(new C1383480lzr()).setDuration(j).start();
                    }
                    return viewViewNullable4.onTouchEvent(motionEvent);
                }
            });
        }
    }
}
