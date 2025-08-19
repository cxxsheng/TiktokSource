package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.Audio2TextSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.AudioSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioComposePageViewPager;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordBtnView;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordViewV3;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.mammon.audiosdk.SAMICore;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584190rDa implements InterfaceC1582650rB6<AbstractC1581920r9v, InterfaceC1582370rAe> {
    public static final C1582400rAh LJIJJLI = new InterfaceC1582370rAe() { // from class: X.0rAh
        @Override // X.InterfaceC1582370rAe
        public final boolean LJI() {
            return false;
        }

        @Override // X.InterfaceC1582370rAe
        public final int LJIIZILJ() {
            return 0;
        }
    };
    public AbstractC1582200rAN LIZIZ;
    public View LIZLLL;
    public LinearLayout LJ;
    public TextView LJFF;
    public TextView LJI;
    public LinearLayout LJII;
    public AudioSectionController LJIIIZ;
    public Audio2TextSectionController LJIIJ;
    public AudioComposePageViewPager LJIIJJI;
    public final InputSectionType LIZ = InputSectionType.AUDIO_COMPOSE;
    public final C1584200rDb LIZJ = new InterfaceC1582370rAe() { // from class: X.0rDb
        @Override // X.InterfaceC1582370rAe
        public final boolean LJI() {
            Audio2TextSectionController audio2TextSectionController = this.LIZ.LJIIJ;
            if (audio2TextSectionController != null) {
                return audio2TextSectionController.f;
            }
            return false;
        }

        @Override // X.InterfaceC1582370rAe
        public final int LJIIZILJ() {
            C1584190rDa c1584190rDa = this.LIZ;
            int i = c1584190rDa.LJIJJ;
            if (i == -1) {
                Integer numLIZ = c1584190rDa.LJIIIIZZ.LIZ();
                Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
                return numLIZ.intValue();
            }
            return i;
        }
    };
    public final PluginProperty<Integer> LJIIIIZZ = InterfaceC1584170rDY.LJIILJJIL;
    public final int LJIIL = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b01);
    public final float LJIILIIL = C1621630sBy.LJJIJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b00));
    public final float LJIILJJIL = C1621630sBy.LJJIJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070aff));
    public final int LJIILL = C1621630sBy.LJ(R.color.__res_0x7f061d67);
    public final int LJIILLIIL = C1621630sBy.LJ(R.color.__res_0x7f061cef);
    public final int LJIIZILJ = C1621630sBy.LJJI();
    public final int LJIJ = R.drawable.__res_0x7f086693;
    public final int LJIJI = R.drawable.__res_0x7f086692;
    public int LJIJJ = -1;

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
        C1618310s6c c1618310s6c;
        if (C1575750qzy.LIZ.getValue().LIZ()) {
            C944170aZI.LIZJ("on Audio2text Section Switch off");
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            if (abstractC1582200rAN != null && (c1618310s6c = abstractC1582200rAN.LJIIJJI) != null) {
                c1618310s6c.o.set(0);
                SAMICore andSet = c1618310s6c.d.getAndSet(null);
                if (andSet != null) {
                    andSet.setListener(null);
                    C1618310s6c.LIZJ(andSet);
                }
            }
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        AudioSectionController audioSectionController = this.LJIIIZ;
        if (audioSectionController != null) {
            C1618310s6c c1618310s6c = audioSectionController.k;
            if (c1618310s6c != null) {
                c1618310s6c.clear();
            }
            MainThreadPostUtils.LIZLLL((Runnable) audioSectionController.f6610m.getValue());
            AudioRecordViewV3 audioRecordViewV3 = audioSectionController.f;
            if (audioRecordViewV3 != null) {
                audioRecordViewV3.LIZIZ();
            }
            AudioComposePageViewPager audioComposePageViewPager = audioSectionController.c;
            if (audioComposePageViewPager != null) {
                audioComposePageViewPager.setCanScroll(true);
            }
        }
        Audio2TextSectionController audio2TextSectionController = this.LJIIJ;
        if (audio2TextSectionController != null) {
            MainThreadPostUtils.LIZLLL((Runnable) audio2TextSectionController.k.getValue());
            MainThreadPostUtils.LIZLLL((Runnable) audio2TextSectionController.l.getValue());
            AudioComposePageViewPager audioComposePageViewPager2 = audio2TextSectionController.c;
            if (audioComposePageViewPager2 != null) {
                audioComposePageViewPager2.setCanScroll(true);
            }
            audio2TextSectionController.f = false;
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        C1618310s6c c1618310s6c;
        View view = this.LIZLLL;
        if (view != null) {
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            int iLJJJIL = 0;
            if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJIL() == 0) {
                iLJJJIL = InputPanelSectionContainer.f6609m;
            } else {
                AbstractC1582200rAN abstractC1582200rAN2 = this.LIZIZ;
                if (abstractC1582200rAN2 != null) {
                    iLJJJIL = abstractC1582200rAN2.LJJJIL();
                }
            }
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        AbstractC1582200rAN abstractC1582200rAN3 = this.LIZIZ;
        if (abstractC1582200rAN3 != null && (c1618310s6c = abstractC1582200rAN3.LJIIJJI) != null) {
            c1618310s6c.p = new InterfaceC1618280s6Z() { // from class: X.0rDd
                @Override // X.InterfaceC1618280s6Z
                public final void LJ() {
                    Audio2TextSectionController audio2TextSectionController = this.a.LJIIJ;
                    if (audio2TextSectionController != null) {
                        audio2TextSectionController.LJ();
                    }
                }

                @Override // X.InterfaceC1618280s6Z
                public final void LIZ(byte[] data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    AudioSectionController audioSectionController = this.a.LJIIIZ;
                    if (audioSectionController != null) {
                        audioSectionController.LIZ(data);
                    }
                }

                @Override // X.InterfaceC1618280s6Z
                public final void LIZIZ(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Audio2TextSectionController audio2TextSectionController = this.a.LJIIJ;
                    if (audio2TextSectionController != null) {
                        audio2TextSectionController.LIZIZ(result);
                    }
                }

                @Override // X.InterfaceC1618280s6Z
                public final void LJFF(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Audio2TextSectionController audio2TextSectionController = this.a.LJIIJ;
                    if (audio2TextSectionController != null) {
                        audio2TextSectionController.LJFF(result);
                    }
                }

                @Override // X.InterfaceC1618280s6Z
                public final void LIZLLL(long j, String str) {
                    AudioSectionController audioSectionController = this.a.LJIIIZ;
                    if (audioSectionController != null) {
                        audioSectionController.LIZLLL(j, str);
                    }
                }
            };
            if (C1575750qzy.LIZ.getValue().LIZ()) {
                C944170aZI.LIZJ("on Audio2text Section Switch on");
                c1618310s6c.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZIZ = panelBridge;
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d424e, (ViewGroup) null);
        this.LIZLLL = viewInflate;
        if (viewInflate == null) {
            return null;
        }
        this.LJIIJJI = (AudioComposePageViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a85);
        this.LJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.container);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cey);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cew);
        this.LJII = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a8k);
        final ArrayList arrayList = new ArrayList();
        if (panelBridge.LJJJJLL()) {
            View viewInflate2 = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d424f, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate2);
            final AudioSectionController audioSectionController = new AudioSectionController(viewInflate2, panelBridge, this.LJIIJJI);
            C1618310s6c c1618310s6c = audioSectionController.b.LJIIJJI;
            if (c1618310s6c == null) {
                C1618310s6c c1618310s6c2 = new C1618310s6c(audioSectionController.b.LJJIJLIJ());
                audioSectionController.k = c1618310s6c2;
                audioSectionController.b.LJIIJJI = c1618310s6c2;
            } else {
                audioSectionController.k = c1618310s6c;
            }
            audioSectionController.d = (AudioRecordBtnView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(audioSectionController.a, R.id.ct7);
            audioSectionController.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(audioSectionController.a, R.id._0ar_res_0x7f0aab81);
            AudioRecordViewV3 audioRecordViewV3 = (AudioRecordViewV3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(audioSectionController.a, R.id.a9o);
            audioSectionController.f = audioRecordViewV3;
            if (audioRecordViewV3 != null) {
                audioRecordViewV3.setFinishListener(audioSectionController.n);
            }
            AudioRecordBtnView audioRecordBtnView = audioSectionController.d;
            if (audioRecordBtnView != null) {
                audioRecordBtnView.setListener(new InterfaceC671220QEj() { // from class: X.0rDf
                    @Override // X.InterfaceC671220QEj
                    public final void LIZ() {
                        if (!C197309121o.LIZIZ(audioSectionController.b.LJJIJL(), C1583280rC7.LIZ)) {
                            audioSectionController.b.LJJLIIIJJIZ(C1583280rC7.LIZIZ);
                            return;
                        }
                        DataCenter dataCenterLJJIJLIJ = audioSectionController.b.LJJIJLIJ();
                        if (dataCenterLJJIJLIJ != null && !C07NN.LIZLLL(dataCenterLJJIJLIJ).hg(PaidInteractEntry.CONTROL_ENTRY_COMMENT)) {
                            return;
                        }
                        AudioComposePageViewPager audioComposePageViewPager = audioSectionController.c;
                        if (audioComposePageViewPager != null) {
                            audioComposePageViewPager.setCanScroll(false);
                        }
                        TextView textView = audioSectionController.e;
                        if (textView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView);
                        }
                        audioSectionController.b.LJJIIZ(true);
                        audioSectionController.b.LJJIIZI(true);
                        audioSectionController.b.LJJII();
                        MainThreadPostUtils.LIZJ((Runnable) audioSectionController.l.getValue(), 200L);
                        AudioSectionController audioSectionController2 = audioSectionController;
                        audioSectionController2.h = false;
                        audioSectionController2.i = false;
                        audioSectionController2.g = false;
                        RxBus.LIZJ().LIZ(new C1529005rx());
                    }

                    @Override // X.InterfaceC671220QEj
                    public final void LIZIZ() {
                        AudioSectionController audioSectionController2 = audioSectionController;
                        TextView textView = audioSectionController2.e;
                        if (textView != null) {
                            UtilityKotlinExtentionsKt.LJIL(textView);
                        }
                        audioSectionController2.b.LJJIIZ(false);
                        audioSectionController2.b.LJJIIZI(false);
                        if (audioSectionController2.j) {
                            audioSectionController2.j = false;
                            return;
                        }
                        MainThreadPostUtils.LIZLLL((Runnable) audioSectionController2.f6610m.getValue());
                        AudioRecordViewV3 audioRecordViewV32 = audioSectionController2.f;
                        if (audioRecordViewV32 != null) {
                            audioRecordViewV32.LIZIZ();
                        }
                        AudioComposePageViewPager audioComposePageViewPager = audioSectionController2.c;
                        if (audioComposePageViewPager != null) {
                            audioComposePageViewPager.setCanScroll(true);
                        }
                        C1618310s6c c1618310s6c3 = audioSectionController2.k;
                        if (c1618310s6c3 != null) {
                            c1618310s6c3.stopRecordAudio(false, true);
                        }
                        UIUtils.setViewVisibility(audioSectionController2.f, 8);
                        audioSectionController2.h = false;
                        audioSectionController2.g = false;
                    }

                    @Override // X.InterfaceC671220QEj
                    public final void LIZLLL(boolean z) {
                        AudioRecordViewV3 audioRecordViewV32;
                        AudioSectionController audioSectionController2 = audioSectionController;
                        if (audioSectionController2.j) {
                            return;
                        }
                        if (!audioSectionController2.g) {
                            if (z) {
                                audioSectionController2.g = true;
                                if (audioSectionController2.h && (audioRecordViewV32 = audioSectionController2.f) != null) {
                                    audioRecordViewV32.LIZJ(3, true);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (z) {
                            return;
                        }
                        audioSectionController2.g = false;
                        if (audioSectionController2.i) {
                            AudioRecordViewV3 audioRecordViewV33 = audioSectionController2.f;
                            if (audioRecordViewV33 == null) {
                                return;
                            }
                            audioRecordViewV33.LIZJ(2, true);
                            return;
                        }
                        AudioRecordViewV3 audioRecordViewV34 = audioSectionController2.f;
                        if (audioRecordViewV34 == null) {
                            return;
                        }
                        audioRecordViewV34.LIZJ(1, true);
                    }

                    @Override // X.InterfaceC671220QEj
                    public final void LIZJ(MotionEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        TextView textView = audioSectionController.e;
                        if (textView != null) {
                            UtilityKotlinExtentionsKt.LJIL(textView);
                        }
                        audioSectionController.b.LJJIIZ(false);
                        audioSectionController.b.LJJIIZI(false);
                        audioSectionController.b.LJJIIJZLJL();
                        AudioSectionController audioSectionController2 = audioSectionController;
                        if (audioSectionController2.j) {
                            audioSectionController2.j = false;
                            return;
                        }
                        C1487450ohY c1487450ohY = C1487450ohY.LIZ;
                        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("type", "move_up"));
                        InterfaceC1448940nhR.LIZ.getClass();
                        C1448910nhO c1448910nhO = C1448920nhP.LIZIZ;
                        C1451820nm5 c1451820nm5 = new C1451820nm5();
                        c1451820nm5.LIZLLL();
                        c1487450ohY.LJFF("community", "audio_comment", mapMapOf, c1448910nhO, c1451820nm5);
                        AudioSectionController audioSectionController3 = audioSectionController;
                        AudioRecordViewV3 audioRecordViewV32 = audioSectionController3.f;
                        if (audioRecordViewV32 != null) {
                            if (event.getEventTime() - event.getDownTime() > 1600 && !audioSectionController3.g) {
                                C1618310s6c c1618310s6c3 = audioSectionController3.k;
                                if (c1618310s6c3 != null) {
                                    c1618310s6c3.stopRecordAudio(true, false);
                                }
                                UIUtils.setViewVisibility(audioRecordViewV32, 8);
                            } else {
                                C1618310s6c c1618310s6c4 = audioSectionController3.k;
                                if (c1618310s6c4 != null) {
                                    c1618310s6c4.stopRecordAudio(false, true);
                                }
                                UIUtils.setViewVisibility(audioRecordViewV32, 8);
                                if (event.getEventTime() - event.getDownTime() < 1600) {
                                    ToastUtil.centerToast(R.string.__res_0x7f11905e);
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("entrance", "voice_pannel");
                                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                                if (iInteractivityInjectService != null) {
                                    iInteractivityInjectService.buildVsRoomLog(null, linkedHashMap);
                                }
                                MiddlewareLiveLogger.inst().sendLog("livesdk_voice_comment_cancel", linkedHashMap, IRoom.class, C274780Aj3.class);
                            }
                            MainThreadPostUtils.LIZLLL((Runnable) audioSectionController3.l.getValue());
                            MainThreadPostUtils.LIZLLL((Runnable) audioSectionController3.f6610m.getValue());
                            audioRecordViewV32.LIZIZ();
                            AudioComposePageViewPager audioComposePageViewPager = audioSectionController3.c;
                            if (audioComposePageViewPager != null) {
                                audioComposePageViewPager.setCanScroll(true);
                            }
                        }
                        AudioSectionController audioSectionController4 = audioSectionController;
                        audioSectionController4.h = false;
                        audioSectionController4.g = false;
                    }
                });
            }
            AudioRecordBtnView audioRecordBtnView2 = audioSectionController.d;
            if (audioRecordBtnView2 != null) {
                audioRecordBtnView2.setFocusable(true);
            }
            AudioRecordBtnView audioRecordBtnView3 = audioSectionController.d;
            if (audioRecordBtnView3 != null) {
                audioRecordBtnView3.setClickable(true);
            }
            AudioRecordBtnView audioRecordBtnView4 = audioSectionController.d;
            if (audioRecordBtnView4 != null) {
                audioRecordBtnView4.setLongClickable(true);
            }
            LiveAccessibilityHelper.LIZIZ(audioSectionController.d, C1621630sBy.LJJIII(R.string.__res_0x7f118db9), true);
            this.LJIIIZ = audioSectionController;
            arrayList.add(viewInflate2);
        }
        if (panelBridge.LJJJJL()) {
            View viewInflate3 = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4250, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate3);
            Audio2TextSectionController audio2TextSectionController = new Audio2TextSectionController(viewInflate3, panelBridge, this.LJIIJJI);
            audio2TextSectionController.LJII();
            this.LJIIJ = audio2TextSectionController;
            arrayList.add(viewInflate3);
        }
        PagerAdapter pagerAdapter = new PagerAdapter(arrayList) { // from class: X.03mV
            public final List<View> a;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList, "data");
                this.a = arrayList;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object object) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(object, "object");
                return Intrinsics.areEqual(view, object);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                View view = this.a.get(i);
                container.addView(view, new ViewGroup.LayoutParams(-1, -1));
                return view;
            }
        };
        AudioComposePageViewPager audioComposePageViewPager = this.LJIIJJI;
        if (audioComposePageViewPager != null) {
            audioComposePageViewPager.setAdapter(pagerAdapter);
        }
        if (arrayList.size() > 1) {
            LinearLayout linearLayout = this.LJ;
            if (linearLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(linearLayout);
            }
            AudioComposePageViewPager audioComposePageViewPager2 = this.LJIIJJI;
            if (audioComposePageViewPager2 != null) {
                audioComposePageViewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0rDc
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) throws Resources.NotFoundException {
                        this.a.LJIIIIZZ(i, false);
                        PluginProperty<Integer> pluginProperty = this.a.LJIIIIZZ;
                        Integer numValueOf = Integer.valueOf(i);
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, numValueOf);
                    }
                });
            }
            TextView textView = this.LJFF;
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 748));
            }
            TextView textView2 = this.LJI;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 749));
            }
            Integer numLIZ = this.LJIIIIZZ.LIZ();
            Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
            LJIIIIZZ(numLIZ.intValue(), true);
        } else {
            LinearLayout linearLayout2 = this.LJ;
            if (linearLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
            }
            if (panelBridge.LJJJJLL()) {
                panelBridge.LJIILJJIL(this.LJIJ);
                this.LJIJJ = 0;
            } else {
                panelBridge.LJIILJJIL(this.LJIJI);
                this.LJIJJ = 1;
            }
        }
        int iLJJJIL = InputPanelSectionContainer.f6609m;
        if (panelBridge.LJJJIL() != 0) {
            iLJJJIL = panelBridge.LJJJIL();
        }
        View view = this.LIZLLL;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        return this.LIZLLL;
    }

    public final void LJIIIIZZ(int i, boolean z) throws Resources.NotFoundException {
        AudioComposePageViewPager audioComposePageViewPager;
        if (i == 0) {
            float f = (this.LJIIZILJ / 2.0f) - (this.LJIIL / 2.0f);
            LinearLayout linearLayout = this.LJII;
            if (linearLayout != null) {
                LayoutParamExtensionsKt.LJIIL(linearLayout, (int) f);
            }
            TextView textView = this.LJFF;
            if (textView != null) {
                textView.setTextColor(this.LJIILLIIL);
                textView.setTextSize(this.LJIILJJIL);
                LiveAccessibilityHelper.LIZJ(textView, C1621630sBy.LJJIII(R.string.__res_0x7f118db9), true, true);
            }
            TextView textView2 = this.LJI;
            if (textView2 != null) {
                textView2.setTextColor(this.LJIILL);
                textView2.setTextSize(this.LJIILIIL);
                LiveAccessibilityHelper.LIZJ(textView2, C1621630sBy.LJJIII(R.string.__res_0x7f118dba), false, true);
            }
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            if (abstractC1582200rAN != null) {
                abstractC1582200rAN.LJIILJJIL(this.LJIJ);
            }
        } else {
            double d = (this.LJIIZILJ / 2.0f) - (this.LJIIL * 1.5d);
            LinearLayout linearLayout2 = this.LJII;
            if (linearLayout2 != null) {
                LayoutParamExtensionsKt.LJIIL(linearLayout2, (int) d);
            }
            TextView textView3 = this.LJI;
            if (textView3 != null) {
                textView3.setTextColor(this.LJIILLIIL);
                textView3.setTextSize(this.LJIILJJIL);
                LiveAccessibilityHelper.LIZJ(textView3, C1621630sBy.LJJIII(R.string.__res_0x7f118dba), true, true);
            }
            TextView textView4 = this.LJFF;
            if (textView4 != null) {
                textView4.setTextColor(this.LJIILL);
                textView4.setTextSize(this.LJIILIIL);
                LiveAccessibilityHelper.LIZJ(textView4, C1621630sBy.LJJIII(R.string.__res_0x7f118db9), false, true);
            }
            AbstractC1582200rAN abstractC1582200rAN2 = this.LIZIZ;
            if (abstractC1582200rAN2 != null) {
                abstractC1582200rAN2.LJIILJJIL(this.LJIJI);
            }
        }
        this.LJIJJ = i;
        if (z && (audioComposePageViewPager = this.LJIIJJI) != null) {
            audioComposePageViewPager.setCurrentItem(i, false);
        }
    }
}
