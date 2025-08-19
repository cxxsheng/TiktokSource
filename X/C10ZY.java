package X;

import Y.ACListenerS75S0100000_38;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService;
import com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct;
import com.ss.android.ugc.aweme.music.model.LunaDiversionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ZY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZY extends C10ZK {
    public TextView h;
    public Disposable i;
    public DiversionMusicianDetailResponse j;
    public boolean k;
    public boolean l;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderFunctionLunaOther";
    }

    @Override // X.C10ZK
    public final void LJJZ() {
        this.k = false;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.h;
    }

    @Override // X.C10ZK
    public final List<TextView> LJJLJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.h);
    }

    @Override // X.C10ZK
    public final boolean canShow() {
        return LJIJ();
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.l = false;
        this.k = false;
        this.j = null;
    }

    public final boolean LJIJ() {
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicianGuideUseLunaArtistAbTestValue() == 4) {
            User user = this.e;
            if (user != null) {
                Intrinsics.checkNotNull(user);
                if (user.getOriginalMusician() != null) {
                    User user2 = this.e;
                    Intrinsics.checkNotNull(user2);
                    OriginalMusician originalMusician = user2.getOriginalMusician();
                    Intrinsics.checkNotNull(originalMusician);
                    if (originalMusician.getLunaDiversion() != null) {
                        User user3 = this.e;
                        Intrinsics.checkNotNull(user3);
                        OriginalMusician originalMusician2 = user3.getOriginalMusician();
                        Intrinsics.checkNotNull(originalMusician2);
                        if (!TextUtils.isEmpty(originalMusician2.getLunaDiversion().getArtistId())) {
                            User user4 = this.e;
                            Intrinsics.checkNotNull(user4);
                            OriginalMusician originalMusician3 = user4.getOriginalMusician();
                            Intrinsics.checkNotNull(originalMusician3);
                            LunaDiversionStruct lunaDiversion = originalMusician3.getLunaDiversion();
                            if (C19295010Tx.LJJIJ(this.e)) {
                                if (!this.l && lunaDiversion.getLunaDiversionBtnMap() != null) {
                                    HashMap<String, LunaDiversionBtnStruct> lunaDiversionBtnMap = lunaDiversion.getLunaDiversionBtnMap();
                                    Intrinsics.checkNotNull(lunaDiversionBtnMap);
                                    if (lunaDiversionBtnMap.get("luna_musician_diversion") != null) {
                                        IMusicProfileService iMusicProfileServiceLJI = MusicProfileServiceImpl.LJI();
                                        User user5 = this.e;
                                        Intrinsics.checkNotNull(user5);
                                        OriginalMusician originalMusician4 = user5.getOriginalMusician();
                                        Intrinsics.checkNotNull(originalMusician4);
                                        String artistId = originalMusician4.getLunaDiversion().getArtistId();
                                        User user6 = this.e;
                                        Intrinsics.checkNotNull(user6);
                                        iMusicProfileServiceLJI.LJ(artistId, user6.getUid(), "button");
                                        this.l = true;
                                    }
                                }
                            } else if (lunaDiversion.getLunaDiversionBtnMap() != null) {
                                HashMap<String, LunaDiversionBtnStruct> lunaDiversionBtnMap2 = lunaDiversion.getLunaDiversionBtnMap();
                                Intrinsics.checkNotNull(lunaDiversionBtnMap2);
                                if (lunaDiversionBtnMap2.get("luna_musician_diversion") != null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
            User user7 = this.e;
            if (user7 != null) {
                Intrinsics.checkNotNull(user7);
                if (user7.getOriginalMusician() != null) {
                    User user8 = this.e;
                    Intrinsics.checkNotNull(user8);
                    OriginalMusician originalMusician5 = user8.getOriginalMusician();
                    Intrinsics.checkNotNull(originalMusician5);
                    if (originalMusician5.getLunaDiversion() != null) {
                        User user9 = this.e;
                        Intrinsics.checkNotNull(user9);
                        OriginalMusician originalMusician6 = user9.getOriginalMusician();
                        Intrinsics.checkNotNull(originalMusician6);
                        if (!TextUtils.isEmpty(originalMusician6.getLunaDiversion().getArtistId())) {
                            User user10 = this.e;
                            Intrinsics.checkNotNull(user10);
                            OriginalMusician originalMusician7 = user10.getOriginalMusician();
                            Intrinsics.checkNotNull(originalMusician7);
                            LunaDiversionStruct lunaDiversion2 = originalMusician7.getLunaDiversion();
                            if (C19295010Tx.LJJIJ(this.e)) {
                                if (!this.l && lunaDiversion2.getLunaDiversionBtnMap() != null) {
                                    HashMap<String, LunaDiversionBtnStruct> lunaDiversionBtnMap3 = lunaDiversion2.getLunaDiversionBtnMap();
                                    Intrinsics.checkNotNull(lunaDiversionBtnMap3);
                                    if (lunaDiversionBtnMap3.get("luna_digital_album_sell") != null) {
                                        IMusicProfileService iMusicProfileServiceLJI2 = MusicProfileServiceImpl.LJI();
                                        User user11 = this.e;
                                        Intrinsics.checkNotNull(user11);
                                        OriginalMusician originalMusician8 = user11.getOriginalMusician();
                                        Intrinsics.checkNotNull(originalMusician8);
                                        String artistId2 = originalMusician8.getLunaDiversion().getArtistId();
                                        User user12 = this.e;
                                        Intrinsics.checkNotNull(user12);
                                        iMusicProfileServiceLJI2.LJ(artistId2, user12.getUid(), "album_selling_button");
                                        this.l = true;
                                    }
                                }
                            } else if (lunaDiversion2.getLunaDiversionBtnMap() != null) {
                                HashMap<String, LunaDiversionBtnStruct> lunaDiversionBtnMap4 = lunaDiversion2.getLunaDiversionBtnMap();
                                Intrinsics.checkNotNull(lunaDiversionBtnMap4);
                                if (lunaDiversionBtnMap4.get("luna_digital_album_sell") != null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0076 A[PHI: r0 r5
      0x0076: PHI (r0v33 com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct) = 
      (r0v32 com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct)
      (r0v38 com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct)
     binds: [B:11:0x0063, B:13:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0076: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:11:0x0063, B:13:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C10ZK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIIL() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZY.LJLIIIL():void");
    }

    @Override // X.C10ZK
    public final void LJLI(float f) {
        TextView textView = this.h;
        if (textView != null) {
            IMExtKt.LJIILLIIL(f, textView);
        }
    }

    @Override // X.C10ZK
    public final void LJLIIL(boolean z) {
        if (z) {
            TextView textView = this.h;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        this.g = z;
    }

    public final HashMap<String, String> LJLJI(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("type", "album_sell");
        if (str == null) {
            str = "";
        }
        map.put("from_group_id", str);
        map.put("from_group_type", "artist");
        if (str2 == null) {
            str2 = "";
        }
        map.put("button_key", str2);
        map.put("page", "musician_personal_homepage");
        return map;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        TextView textView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.keo);
        } else {
            textView = null;
        }
        this.h = textView;
        C564520LyJ.LIZ(textView);
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setBackgroundResource(C19308710Ze.LIZ());
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), C19308710Ze.LIZIZ()));
        }
        TextView textView4 = this.h;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS75S0100000_38(this, 26));
        }
        return this.h;
    }

    @Override // X.C10ZK
    public final void LJLIL(User user, boolean z) {
        this.e = user;
        this.d = z;
        if (user != null && ((!C19295010Tx.LJJIJ(user) || LJJJLIIL()) && user.getOriginalMusician() != null)) {
            OriginalMusician originalMusician = user.getOriginalMusician();
            Intrinsics.checkNotNull(originalMusician);
            if (originalMusician.getLunaDiversion() != null) {
                OriginalMusician originalMusician2 = user.getOriginalMusician();
                Intrinsics.checkNotNull(originalMusician2);
                if (!TextUtils.isEmpty(originalMusician2.getLunaDiversion().getArtistId())) {
                    String uid = user.getUid();
                    IDspApiHelper iDspApiHelperCreateIDspApiHelperbyMonsterPlugin = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false);
                    if (uid == null) {
                        uid = "";
                    }
                    this.i = iDspApiHelperCreateIDspApiHelperbyMonsterPlugin.getArtistInfo(uid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 697), 116), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(418), 116));
                    return;
                }
            }
        }
        Disposable disposable = this.i;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
        this.i = null;
    }
}
