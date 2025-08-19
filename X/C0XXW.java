package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXW extends C0XXI {
    @Override // X.AbstractC854350XWs
    public final void LIZIZ() {
    }

    @Override // X.AbstractC854350XWs
    public final boolean LIZ() {
        return MuteModeService.LIZIZ.isMuteExperimentOpen();
    }

    @Override // X.AbstractC854350XWs
    public final void LJ() {
        String strLJI;
        if (MuteModeService.LIZIZ.LJII()) {
            C854460XXd c854460XXd = C854460XXd.LIZIZ;
            C0XXG<C0XX8> c0xxg = this.e;
            C0XX8 c0xx8 = this.d;
            if (c0xx8 == null || (strLJI = c0xx8.LJI()) == null) {
                strLJI = "取消静音";
            }
            c854460XXd.LIZLLL(c0xxg, true, strLJI);
            return;
        }
        C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXW(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    public final void LJIIIIZZ(final boolean z) throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0GDX
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                int i;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                    if (z) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    BaseResponse pushSettingItem = c2397761Imx.setPushSettingItem("silence_mode_state", i);
                    if (pushSettingItem != null) {
                        emitter.onSuccess(pushSettingItem);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut1.ui.hpcontroller.MuteHomePageControllerBtnComponent$openMute$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.tryOnError(e);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0XXX
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent("打开抖音时默认静音失败！");
                DuxToastTopLocation duxToastTopLocation = new DuxToastTopLocation(0, C1BMF.LIZ);
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = this.a.LIZ.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                duxToastV2.LJFF(fragmentActivityRequireActivity, duxToastTextContent, null, duxToastTopLocation, 3000, true, true, false);
                C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                int i;
                String str;
                Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                MuteModeService.LIZIZ.LJIIIZ(i, Boolean.TRUE, "homepage_control");
                C0XXW c0xxw = this;
                boolean z2 = z;
                c0xxw.getClass();
                if (z2) {
                    str = "open";
                } else {
                    str = "off";
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("open_mute_setting", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str)), "com.ss.android.ugc.aweme.mute.mutebusiness.ui.hpcontroller.MuteHomePageControllerBtnComponent", "com.ss.android.ugc.aweme.mute.mutebusiness.ui.hpcontroller.MuteHomePageControllerBtnComponent", "mobMute", "(Z)V", "0");
            }
        });
    }

    public final void showToast(String str) {
        DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(str);
        DuxToastTopLocation duxToastTopLocation = new DuxToastTopLocation(0, C1BMF.LIZ);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this.a.LIZ.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        duxToastV2.LJFF(fragmentActivityRequireActivity, duxToastTextContent, null, duxToastTopLocation, 3000, true, true, false);
    }

    @Override // X.C0XXI
    public final void LJI(View view) throws Throwable {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        String enterMethod;
        String strLJI;
        Intrinsics.checkNotNullParameter(view, "view");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
            if (!MuteModeService.LIZIZ.LJII()) {
                LJIIIIZZ(true);
                showToast("已开启：打开抖音时默认静音");
                C854460XXd c854460XXd = C854460XXd.LIZIZ;
                C0XXG<C0XX8> c0xxg = this.e;
                C0XX8 c0xx8 = this.d;
                if (c0xx8 == null || (strLJI = c0xx8.LJI()) == null) {
                    strLJI = "取消静音";
                }
                c854460XXd.LIZLLL(c0xxg, true, strLJI);
            } else {
                LJIIIIZZ(false);
                showToast("已关闭：打开抖音时默认静音");
                C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
            }
            C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility != null) {
                mPFHomePageControllerAbility.ck1(this.a.LIZJ);
            }
            C0XXT mPFHomePageControllerAbility2 = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility2 == null || (enterMethod = mPFHomePageControllerAbility2.getEnterMethod()) == null) {
                enterMethod = "click";
            }
            C0XFU.LIZ(enterMethod, "silence", "");
            return;
        }
        C0XXT mPFHomePageControllerAbility3 = EzHomePage.getMPFHomePageControllerAbility();
        if (mPFHomePageControllerAbility3 == null) {
            return;
        }
        mPFHomePageControllerAbility3.ie("empty");
    }
}
