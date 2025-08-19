package X;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.widget.ToolItemFrameLayout;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0nb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445040nb9 implements InterfaceC1444400na7, InterfaceC1445630nc6 {
    public final StartLiveScene a;
    public InterfaceC672850QKq b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1445630nc6
    public final void WV() throws Resources.NotFoundException {
        LIZ(this.a.LIZLLL());
    }

    public C1445040nb9(StartLiveScene startScene) {
        Intrinsics.checkNotNullParameter(startScene, "startScene");
        this.a = startScene;
        BroadcastService.Companion.getClass();
        this.b = ((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LJIIJJI.get();
    }

    public final void LIZ(LiveMode liveMode) throws Resources.NotFoundException {
        String backgroundByUserId;
        Resources resources;
        Resources resources2;
        Resources resources3;
        boolean z;
        InterfaceC1445070nbC interfaceC1445070nbCLJ;
        boolean z2;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        boolean z3;
        if (liveMode == null) {
            return;
        }
        View mRootView = this.a.getMRootView();
        if (mRootView != null) {
            if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.MEDIA) {
                z3 = true;
            } else {
                z3 = false;
            }
            mRootView.setClickable(z3);
        }
        if (liveMode == LiveMode.AUDIO) {
            LiveAudioBgConfig value = C902770ZMy.LIZ.getValue();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            backgroundByUserId = LiveAudioBgConfig.getBackgroundByUserId(value, currentUserIdStr);
        } else {
            backgroundByUserId = null;
        }
        InterfaceC672850QKq interfaceC672850QKq = this.b;
        if (interfaceC672850QKq != null && (interfaceC1445070nbCLJ = interfaceC672850QKq.LJ()) != null) {
            if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.MEDIA) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC1445070nbCLJ.G0(backgroundByUserId, z2);
        }
        InterfaceC1445130nbI interfaceC1445130nbI = this.a.f5631m;
        if (interfaceC1445130nbI != null) {
            if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.MEDIA) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1445130nbI.G0(backgroundByUserId, z);
        }
        InterfaceC1444590naQ interfaceC1444590naQ = (InterfaceC1444590naQ) C1445410nbk.LIZJ().LIZIZ().LIZ(InterfaceC1444590naQ.class);
        HSImageView hSImageView = (HSImageView) this.a.findViewById(R.id.vbn);
        if (hSImageView != null && interfaceC1444590naQ != null) {
            interfaceC1444590naQ.LIZLLL(hSImageView, liveMode);
        }
        int i = C1132904Om.LIZ[liveMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Fragment fragment = this.a.c;
                        if (fragment != null && (resources3 = fragment.getResources()) != null) {
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, R.color.__res_0x7f06209e);
                            View viewFindViewById = this.a.findViewById(R.id.yyv);
                            if (viewFindViewById != null) {
                                viewFindViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            }
                        }
                        View viewFindViewById2 = this.a.findViewById(R.id.ukp);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                        TextView textView = (TextView) this.a.findViewById(R.id.ukp);
                        if (textView != null) {
                            textView.setText(new SSettingKey<String>() { // from class: X.0nbB
                            }.getValue());
                        }
                        TextView textView2 = (TextView) this.a.findViewById(R.id.ukp);
                        if (textView2 != null) {
                            textView2.setText(StringsKt__StringsJVMKt.replace$default(textView2.getText().toString(), "录屏", "手游", false, 4, (Object) null));
                        }
                        View viewFindViewById3 = this.a.findViewById(R.id.ujb);
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(0);
                        }
                        View viewFindViewById4 = this.a.findViewById(R.id.a___res_0x7f0a0ce7);
                        if (viewFindViewById4 != null) {
                            viewFindViewById4.setVisibility(8);
                        }
                        ToolItemFrameLayout toolItemFrameLayout = (ToolItemFrameLayout) this.a.findViewById(R.id.uer);
                        if (toolItemFrameLayout != null) {
                            toolItemFrameLayout.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Fragment fragment2 = this.a.c;
                if (fragment2 != null && (resources2 = fragment2.getResources()) != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, android.R.color.transparent);
                    View viewFindViewById5 = this.a.findViewById(R.id.yyv);
                    if (viewFindViewById5 != null) {
                        viewFindViewById5.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                }
                View viewFindViewById6 = this.a.findViewById(R.id.ukp);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(8);
                }
                View viewFindViewById7 = this.a.findViewById(R.id.ujb);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setVisibility(8);
                }
                View viewFindViewById8 = this.a.findViewById(R.id.a___res_0x7f0a0ce7);
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(8);
                }
                ToolItemFrameLayout toolItemFrameLayout2 = (ToolItemFrameLayout) this.a.findViewById(R.id.uer);
                if (toolItemFrameLayout2 == null) {
                    return;
                }
                toolItemFrameLayout2.setVisibility(0);
                return;
            }
            Fragment fragment3 = this.a.c;
            if (fragment3 != null && (resources = fragment3.getResources()) != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06209e);
                View viewFindViewById9 = this.a.findViewById(R.id.yyv);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3);
                }
            }
            View viewFindViewById10 = this.a.findViewById(R.id.ukp);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(8);
            }
            View viewFindViewById11 = this.a.findViewById(R.id.ujb);
            if (viewFindViewById11 != null) {
                viewFindViewById11.setVisibility(0);
            }
            View viewFindViewById12 = this.a.findViewById(R.id.a___res_0x7f0a0ce7);
            if (viewFindViewById12 != null) {
                viewFindViewById12.setVisibility(8);
            }
            ToolItemFrameLayout toolItemFrameLayout3 = (ToolItemFrameLayout) this.a.findViewById(R.id.uer);
            if (toolItemFrameLayout3 == null) {
                return;
            }
            toolItemFrameLayout3.setVisibility(8);
            return;
        }
        Resources resources4 = this.a.c.getResources();
        if (resources4 != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources4, android.R.color.transparent);
            View viewFindViewById13 = this.a.findViewById(R.id.yyv);
            if (viewFindViewById13 != null) {
                viewFindViewById13.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4);
            }
        }
        View viewFindViewById14 = this.a.findViewById(R.id.ujb);
        if (viewFindViewById14 != null) {
            viewFindViewById14.setVisibility(8);
        }
        View viewFindViewById15 = this.a.findViewById(R.id.ukp);
        if (viewFindViewById15 != null) {
            viewFindViewById15.setVisibility(8);
        }
        View viewFindViewById16 = this.a.findViewById(R.id.a___res_0x7f0a0ce7);
        if (viewFindViewById16 != null) {
            viewFindViewById16.setVisibility(8);
        }
        ToolItemFrameLayout toolItemFrameLayout4 = (ToolItemFrameLayout) this.a.findViewById(R.id.uer);
        if (toolItemFrameLayout4 == null) {
            return;
        }
        toolItemFrameLayout4.setVisibility(8);
    }

    @Override // X.InterfaceC1444400na7
    public final void G2(LiveMode liveMode, LiveMode mode) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LIZ(mode);
    }
}
