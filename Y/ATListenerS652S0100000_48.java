package Y;

import X.C19264210Ib;
import X.C1DXQ;
import X.C1DXS;
import X.C2238431CcY;
import X.C2254881D7j;
import X.InterfaceC2254871D7i;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;
import com.ss.android.ugc.aweme.forward.editdialog.QuickShareDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textreflive.TextRefLiveCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar.MessageSideBarUi;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ATListenerS652S0100000_48 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS652S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$4(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        ((TextRefLiveCellUI) aTListenerS652S0100000_48.l0).getGestureDetector().onTouch(view, motionEvent);
        return true;
    }

    public static final boolean onTouch$6(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        MessageSideBarUi messageSideBarUi = (MessageSideBarUi) aTListenerS652S0100000_48.l0;
        Intrinsics.checkNotNull(view);
        return messageSideBarUi.onEntranceTouchWithPreFetch(view, motionEvent);
    }

    public static final boolean onTouch$7(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        MessageSideBarUi messageSideBarUi = (MessageSideBarUi) aTListenerS652S0100000_48.l0;
        Intrinsics.checkNotNull(view);
        return messageSideBarUi.onEntranceTouchOld(view, motionEvent);
    }

    public static final boolean onTouch$2(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        C2238431CcY vm;
        LiveData liveData;
        if (motionEvent.getAction() == 0 && (vm = ((QuickShareDialog) aTListenerS652S0100000_48.l0).getVM()) != null && (liveData = vm.f) != null) {
            liveData.postValue(new Object() { // from class: X.1CcT
            });
            return true;
        }
        return true;
    }

    public static final boolean onTouch$5(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        ViewPager2 viewPager2 = ((EffectListDialogFragment) aTListenerS652S0100000_48.l0).viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0).onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$11(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        C1DXQ c1dxq = (C1DXQ) aTListenerS652S0100000_48.l0;
        c1dxq.getClass();
        if (view != null && motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    if (c1dxq.q > 0 && c1dxq.a != 0) {
                        if (System.currentTimeMillis() - c1dxq.q < 500) {
                            c1dxq.r2(view);
                        }
                    } else {
                        return false;
                    }
                }
                return true;
            }
            c1dxq.q = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        if (ScreenInBurnStrategyV6Experiment.LIZ()) {
            Intrinsics.checkNotNull(motionEvent);
            EventBusWrapper.post(new C2254881D7j(motionEvent, (InterfaceC2254871D7i) aTListenerS652S0100000_48.l0));
        }
        InterfaceC2254871D7i interfaceC2254871D7i = (InterfaceC2254871D7i) aTListenerS652S0100000_48.l0;
        Intrinsics.checkNotNull(view);
        return interfaceC2254871D7i.LIZJ(motionEvent, view);
    }

    public static final boolean onTouch$9(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        Drawable drawableMutate;
        Drawable background;
        if (view != null && (background = view.getBackground()) != null) {
            drawableMutate = background.mutate();
        } else {
            drawableMutate = null;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && drawableMutate != null) {
                ((BottomSheetDeleteDialog) aTListenerS652S0100000_48.l0).doDrawableAlpha(drawableMutate, 255, 0);
                return false;
            }
        } else if (drawableMutate != null) {
            ((BottomSheetDeleteDialog) aTListenerS652S0100000_48.l0).doDrawableAlpha(drawableMutate, 0, 255);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        if (!((FormatLiveInputUI) aTListenerS652S0100000_48.l0).isAudioPermissionReady(motionEvent)) {
            return true;
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            IFormatLiveConvContentPlayerApi playerApi = ((FormatLiveInputUI) aTListenerS652S0100000_48.l0).getPlayerApi();
            if (playerApi != null) {
                playerApi.dismissVolatileComponent();
            }
            FormatLiveLogServiceLogic logServiceLogic = ((FormatLiveInputUI) aTListenerS652S0100000_48.l0).getLogServiceLogic();
            if (logServiceLogic != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("input_content_type", ((FormatLiveInputUI) aTListenerS652S0100000_48.l0).currentMode.getTypeName());
                logServiceLogic.LJIIZILJ("avatar_live_click_input", linkedHashMap);
            }
        }
        IFormatLiveAudioUiApi audioUiApi = ((FormatLiveInputUI) aTListenerS652S0100000_48.l0).getAudioUiApi();
        if (audioUiApi != null) {
            audioUiApi.onTouch(view, motionEvent);
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        if (motionEvent != null && ((BrowseRecordView) aTListenerS652S0100000_48.l0).LJJIJIIJIL().isEnabled()) {
            int action = motionEvent.getAction();
            TextView textView = null;
            if (action != 0) {
                if (action == 1 || action == 3) {
                    View view2 = ((BrowseRecordView) aTListenerS652S0100000_48.l0).r;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAvatarsLayout");
                        view2 = null;
                    }
                    view2.setAlpha(1.0f);
                    TextView textView2 = ((BrowseRecordView) aTListenerS652S0100000_48.l0).u;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                    } else {
                        textView = textView2;
                    }
                    textView.setAlpha(1.0f);
                    return false;
                }
            } else {
                View view3 = ((BrowseRecordView) aTListenerS652S0100000_48.l0).r;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarsLayout");
                    view3 = null;
                }
                view3.setAlpha(0.75f);
                TextView textView3 = ((BrowseRecordView) aTListenerS652S0100000_48.l0).u;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBrowseRecordContent");
                } else {
                    textView = textView3;
                }
                textView.setAlpha(0.75f);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$10(Y.ATListenerS652S0100000_48 r4, android.view.View r5, android.view.MotionEvent r6) {
        /*
            int r0 = r6.getAction()
            r1 = r0 & 255(0xff, float:3.57E-43)
            r3 = 1
            if (r1 == 0) goto L31
            if (r1 == r3) goto L12
            r0 = 5
            if (r1 == r0) goto L31
            r0 = 6
            if (r1 == r0) goto L12
        L11:
            return r3
        L12:
            long r5 = r6.getEventTime()
            java.lang.Object r4 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene r4 = (com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene) r4
            long r0 = r4.E
            long r5 = r5 - r0
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L11
            java.lang.Object r0 = r4.getUiActions()
            X.1Cbk r0 = (X.C2237931Cbk) r0
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r0.LJIIJ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
            return r3
        L31:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene r0 = (com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene) r0
            com.bytedance.als.ui.state.StateContainer r0 = r0.getUiStates()
            java.lang.Object r0 = r0.getState()
            X.1Cbl r0 = (X.C2237941Cbl) r0
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L4d
            java.lang.Object r2 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene r2 = (com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene) r2
            long r0 = r6.getDownTime()
            r2.E = r0
        L4d:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene r0 = (com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene) r0
            java.lang.Object r0 = r0.getUiActions()
            X.1Cbk r0 = (X.C2237931Cbk) r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.LJIIIZ
            r0.invoke()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS652S0100000_48.onTouch$10(Y.ATListenerS652S0100000_48, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$8(ATListenerS652S0100000_48 aTListenerS652S0100000_48, View view, MotionEvent motionEvent) {
        C19264210Ib c19264210Ib;
        if (view == null || motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                C1DXS c1dxs = (C1DXS) aTListenerS652S0100000_48.l0;
                if (c1dxs.LJIIJ <= 0 || (c19264210Ib = (C19264210Ib) c1dxs.LIZLLL) == null || c19264210Ib.LIZ == null) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1DXS c1dxs2 = (C1DXS) aTListenerS652S0100000_48.l0;
                if (jCurrentTimeMillis - c1dxs2.LJIIJ < c1dxs2.LJIIIZ) {
                    c1dxs2.LJJ(view);
                }
            }
            return true;
        }
        ((C1DXS) aTListenerS652S0100000_48.l0).LJIIJ = System.currentTimeMillis();
        return true;
    }
}
