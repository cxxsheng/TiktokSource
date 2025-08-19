package X;

import Y.AObjectS134S0300000_33;
import Y.AObjectS165S0100000_28;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import Y.AObserverS242S0100000_12;
import Y.AObserverS263S0100000_33;
import Y.AObserverS397S0200000_33;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameUiConfigSettings;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0tbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676140tbt extends C818150VwQ implements IMuteModeChangeListener {
    public final C1675280taV a;
    public C1676090tbo b;
    public FeedDirectPlayCardViewModel c;
    public FeedDirectPlayCardInfo d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public FlippableViewPager i;
    public float j;
    public final C1676130tbs k = new C1676130tbs(this);
    public final C1676120tbr l = new C1676120tbr(this);

    public final String U() {
        Aweme aweme = getAweme();
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final C1676390tcI W() {
        String appId;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo = this.d;
        if (feedDirectPlayCardInfo != null) {
            appId = feedDirectPlayCardInfo.getAppId();
        } else {
            appId = null;
        }
        return C1676310tcA.LJIILJJIL(appId);
    }

    public final Aweme getAweme() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public final C1676200tbz V() {
        String aid;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return C1676310tcA.LJIILL(aid);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        C1676390tcI c1676390tcIW = W();
        if (c1676390tcIW != null) {
            c1676390tcIW.LJIIIIZZ();
        }
        this.d = null;
        MuteModeService.LIZIZ.removeMuteStatusChangeListener(this);
    }

    public final void Vi() {
        String strLJJIII;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        AlienCardTemplateInteractionView alienCardTemplateInteractionView;
        C1676200tbz c1676200tbzV = V();
        if (c1676200tbzV != null) {
            C1676150tbu c1676150tbu = c1676200tbzV.LIZLLL;
            c1676150tbu.LIZ = System.currentTimeMillis();
            if (c1676150tbu.LIZIZ) {
                if (!c1676200tbzV.LIZ()) {
                    strLJJIII = "继续游戏";
                } else if (!c1676200tbzV.LIZIZ()) {
                    strLJJIII = "继续试玩";
                } else {
                    C1676200tbz c1676200tbzV2 = V();
                    if (c1676200tbzV2 != null && (feedDirectPlayCardInfo = c1676200tbzV2.LIZJ) != null && feedDirectPlayCardInfo.isInnerJump()) {
                        strLJJIII = FeedDirectPlayGameUiConfigSettings.LIZ().LIZ();
                    } else {
                        strLJJIII = FeedDirectPlayGameUiConfigSettings.LIZ().LJJIII();
                    }
                }
                C1675280taV c1675280taV = this.a;
                if (c1675280taV != null && (alienCardTemplateInteractionView = c1675280taV.LJII) != null) {
                    alienCardTemplateInteractionView.setText(strLJJIII);
                }
            }
        }
    }

    public static boolean X() {
        ArrayList arrayList;
        ArrayList arrayList2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHuaweiOrHonor: ");
        sb.append(RomUtils.isHuaweiOrHonor());
        sb.append(", harmonyOSVersion=");
        sb.append(C0HJO.LIZ());
        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
        if (!RomUtils.isHuaweiOrHonor()) {
            return false;
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) C0HJO.LIZ(), new String[]{"."}, false, 0, 6, (Object) null);
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) "4.0.0", new String[]{"."}, false, 0, 6, (Object) null);
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it2 = listSplit$default2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.har5", "ishar1osvegre3oreq", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C0HJO.LIZIZ(arrayList, arrayList2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b0() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1676140tbt.b0():void");
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
    public final void onMuteModeHearVoiceStatusChanged(boolean z) {
        IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
    }

    public C1676140tbt(C1675280taV c1675280taV) {
        this.a = c1675280taV;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
    public final void onMuteModeStatusChanged(int i) {
        C1676390tcI c1676390tcIW;
        boolean z;
        if (this.g && (c1676390tcIW = W()) != null) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            c1676390tcIW.LJ(z, true);
        }
    }

    public final void c0(Integer num) {
        C1676090tbo c1676090tbo = this.b;
        if (c1676090tbo != null) {
            View view = c1676090tbo.d;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                view = null;
            }
            if (view.getVisibility() == 0 && num != null) {
                View view3 = c1676090tbo.d;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                } else {
                    view2 = view3;
                }
                view2.setBackgroundColor(num.intValue());
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (this.c == null) {
            this.c = C1676310tcA.LJIIL();
        }
        C1676090tbo c1676090tbo = this.b;
        if (c1676090tbo != null && c1676090tbo.getSurface() != null) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tbv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b0();
                }
            });
        }
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        muteModeService.addMuteStatusChangeListener(this);
        C1676390tcI c1676390tcIW = W();
        if (c1676390tcIW != null) {
            c1676390tcIW.LJ(muteModeService.LIZIZ(), false);
        }
    }

    public final void T(C1676390tcI c1676390tcI) {
        Surface surface;
        int renderWidth;
        Bundle bundle = new Bundle();
        C1676090tbo c1676090tbo = this.b;
        if (c1676090tbo != null) {
            surface = c1676090tbo.getSurface();
        } else {
            surface = null;
        }
        bundle.putParcelable("feed_surface", surface);
        int renderHeight = 0;
        bundle.putInt("feed_surface_x", 0);
        bundle.putInt("feed_surface_y", C14HE.LJIIJJI());
        C1676090tbo c1676090tbo2 = this.b;
        if (c1676090tbo2 != null) {
            renderWidth = c1676090tbo2.getRenderWidth();
        } else {
            renderWidth = 0;
        }
        bundle.putInt("feed_surface_width", renderWidth);
        C1676090tbo c1676090tbo3 = this.b;
        if (c1676090tbo3 != null) {
            renderHeight = c1676090tbo3.getRenderHeight();
        }
        bundle.putInt("feed_surface_height", renderHeight);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game bind surface hasBound=");
        sb.append(c1676390tcI.LJIIL);
        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
        if (c1676390tcI.LJIIL && !Intrinsics.areEqual(c1676390tcI.LJIIJJI.isUnityNativeGame(), Boolean.TRUE)) {
            return;
        }
        c1676390tcI.LJIIL = true;
        c1676390tcI.LIZLLL(bundle, "command_bind_direct_play_surface");
    }

    public final void Z(AlienCardClickEventType clickType) {
        Unit unit;
        C1676390tcI c1676390tcIW = W();
        if (c1676390tcIW != null) {
            this.e = true;
            FeedDirectPlayCardInfo feedDirectPlayCardInfo = this.d;
            boolean z = false;
            if (feedDirectPlayCardInfo != null && Intrinsics.areEqual(feedDirectPlayCardInfo.isLandScape(), Boolean.TRUE) && X()) {
                z = true;
            }
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            try {
                if (c1676390tcIW.LIZIZ != null) {
                    FeedDirectPlayCardInfo feedDirectPlayCardInfo2 = c1676390tcIW.LJIIJJI;
                    c1676390tcIW.LJIIJ.LIZLLL.LIZIZ = true;
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    ArrayList<String> contentList = feedDirectPlayCardInfo2.getContentList();
                    if (contentList != null) {
                        Iterator<String> it = contentList.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                    }
                    jSONObject.put("is_subscribed", feedDirectPlayCardInfo2.isSubscribed());
                    jSONObject.put("game_scene", feedDirectPlayCardInfo2.getGameScene());
                    jSONObject.put("content_ids", jSONArray);
                    jSONObject.put("use_landscape_rotation_animation", z);
                    jSONObject.put("timeout_sec", feedDirectPlayCardInfo2.getTimeoutSec());
                    jSONObject.put("mp_name", feedDirectPlayCardInfo2.getMpName());
                    jSONObject.put("jump_icon", feedDirectPlayCardInfo2.getJumpIcon());
                    if (feedDirectPlayCardInfo2.isInnerJump()) {
                        jSONObject.put("jump_schema", feedDirectPlayCardInfo2.getJumpSchema());
                    }
                    if (clickType != AlienCardClickEventType.COMMON_ENTER_BUTTON) {
                        if (clickType == AlienCardClickEventType.COMMON_ENTER_CARD) {
                            jSONObject.put("enter_type", "feedplay_game");
                        }
                    } else {
                        jSONObject.put("enter_type", "feedplay_btn");
                    }
                    C1676390tcI.LJII(c1676390tcIW, null, false, true, jSONObject, 3);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "enga", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null && fragment.getActivity() != null) {
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            feedItemFragmentVM.b.observe(fragment, new AObserverS397S0200000_33(this, new AObjectS165S0100000_28(this, 90), 9));
            feedItemFragmentVM.N4.observe(fragment, new C510050Jse(new ALambdaS506S0200000_33(this, (C1676140tbt) new AObjectS170S0100000_33(this, 270), (Observer<Object>) 43)));
            feedItemFragmentVM.M4.observe(fragment, new C510050Jse(new ALambdaS506S0200000_33(this, (C1676140tbt) new AObjectS170S0100000_33(this, 271), (Observer<Object>) 43)));
            FeedDirectPlayCardViewModel feedDirectPlayCardViewModel = this.c;
            if (feedDirectPlayCardViewModel != null) {
                feedDirectPlayCardViewModel.a.observe(fragment, new AObserverS397S0200000_33(this, new AObjectS170S0100000_33(this, 272), 9));
                feedDirectPlayCardViewModel.b.observe(fragment, new AObserverS397S0200000_33(this, new AObjectS87S0200000_33(this, fragment, 24), 9));
                feedDirectPlayCardViewModel.e.observe(fragment, new AObserverS242S0100000_12(this, 8));
                feedDirectPlayCardViewModel.f.observe(fragment, new AObserverS242S0100000_12(this, 9));
                feedDirectPlayCardViewModel.g.observe(fragment, new AObserverS397S0200000_33(this, new AObjectS170S0100000_33(this, 273), 9));
                feedDirectPlayCardViewModel.h.observe(fragment, new AObserverS397S0200000_33(this, new AObjectS134S0300000_33(this, feedDirectPlayCardViewModel, fragment, 1), 9));
                feedDirectPlayCardViewModel.i.observe(fragment, new AObserverS263S0100000_33(this, 141));
            }
        }
    }

    public final void Y(boolean z) {
        LiveData liveData;
        String aid;
        Bundle bundleExecuteCommand;
        C1676090tbo c1676090tbo;
        LiveData liveData2;
        String aid2;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        this.f = z;
        this.g = z;
        String aid3 = null;
        if (z) {
            if (this.d == null) {
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(aid2);
                if (c1676200tbzLJIILL != null) {
                    feedDirectPlayCardInfo = c1676200tbzLJIILL.LIZJ;
                } else {
                    feedDirectPlayCardInfo = null;
                }
                this.d = feedDirectPlayCardInfo;
            }
            C1676390tcI c1676390tcIW = W();
            if (c1676390tcIW != null) {
                c1676390tcIW.LIZJ();
            }
            C1676200tbz c1676200tbzV = V();
            if ((c1676200tbzV == null || !c1676200tbzV.LIZIZ()) && (c1676090tbo = this.b) != null) {
                c1676090tbo.LIZ(true);
            }
            FeedDirectPlayCardViewModel feedDirectPlayCardViewModel = this.c;
            if (feedDirectPlayCardViewModel != null && (liveData2 = (LiveData) feedDirectPlayCardViewModel.d.getValue()) != null) {
                liveData2.setValue(getAweme());
            }
            Vi();
        } else {
            C1676090tbo c1676090tbo2 = this.b;
            if (c1676090tbo2 != null) {
                c1676090tbo2.LIZ(false);
            }
            C1676390tcI c1676390tcIW2 = W();
            if (c1676390tcIW2 != null) {
                c1676390tcIW2.LIZ();
            }
            FeedDirectPlayCardViewModel feedDirectPlayCardViewModel2 = this.c;
            if (feedDirectPlayCardViewModel2 != null && (liveData = (LiveData) feedDirectPlayCardViewModel2.d.getValue()) != null) {
                liveData.setValue(null);
            }
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && aweme2.isAd()) {
            if (z) {
                C1676310tcA.LIZIZ(U(), "draw_ad", "show");
            } else {
                C1676310tcA.LIZIZ(U(), "draw_ad", "show_over");
            }
            C1676200tbz c1676200tbzV2 = V();
            if (c1676200tbzV2 != null && c1676200tbzV2.LIZIZ()) {
                if (z) {
                    C1676310tcA.LIZIZ(U(), "background_ad", "othershow");
                } else {
                    C1676310tcA.LIZIZ(U(), "background_ad", "othershow_over");
                }
            }
        }
        C1676390tcI c1676390tcIW3 = W();
        if (c1676390tcIW3 != null) {
            c1676390tcIW3.LJII = z;
            try {
                IBdpAppInstance iBdpAppInstance = c1676390tcIW3.LIZIZ;
                if (iBdpAppInstance != null) {
                    Bundle bundle = new Bundle();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_selected", z);
                    bundle.putString("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    bundleExecuteCommand = iBdpAppInstance.executeCommand("command_card_select_status", bundle);
                } else {
                    bundleExecuteCommand = null;
                }
                Result.m1866constructorimpl(bundleExecuteCommand);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "usel1sta", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (z) {
                if (c1676390tcIW3.LJFF) {
                    c1676390tcIW3.LJFF = false;
                    Bundle bundle2 = c1676390tcIW3.LJIILIIL;
                    if (bundle2 != null) {
                        bundle2.putLong("duration", System.currentTimeMillis() - c1676390tcIW3.LJ);
                    }
                    FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
                    if (feedDirectPlayCardViewModelLJIIL != null) {
                        feedDirectPlayCardViewModelLJIIL.Yk1(c1676390tcIW3.LJIIJJI, FeedGameEvent.SHOW);
                    }
                    if (!c1676390tcIW3.LJIIJ.LIZ()) {
                        Aweme aweme3 = c1676390tcIW3.LJIIJ.LIZIZ;
                        if (aweme3 != null) {
                            aid3 = aweme3.getAid();
                        }
                        C1676310tcA.LIZJ("mp_show", aid3, c1676390tcIW3.LJIILIIL, null, null, null);
                        return;
                    }
                    if (!c1676390tcIW3.LJIIJ.LIZIZ()) {
                        return;
                    }
                    Aweme aweme4 = c1676390tcIW3.LJIIJ.LIZIZ;
                    if (aweme4 != null) {
                        aid3 = aweme4.getAid();
                    }
                    C1676310tcA.LJ("mp_show", aid3);
                    return;
                }
                if (!c1676390tcIW3.LJIIJ.LIZ()) {
                    Aweme aweme5 = c1676390tcIW3.LJIIJ.LIZIZ;
                    if (aweme5 != null) {
                        aid = aweme5.getAid();
                    } else {
                        aid = null;
                    }
                    C1676310tcA.LIZJ("mp_show", aid, null, null, null, null);
                    return;
                }
                if (!c1676390tcIW3.LJIIJ.LIZIZ()) {
                    return;
                }
                Aweme aweme6 = c1676390tcIW3.LJIIJ.LIZIZ;
                if (aweme6 != null) {
                    aid3 = aweme6.getAid();
                }
                C1676310tcA.LJ("mp_show", aid3);
            }
        }
    }

    public final void d0(Pair<Integer, Integer> pair) {
        boolean zAreEqual;
        Drawable[] drawableArr;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Drawable[] drawableArr2;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo = this.d;
        if (feedDirectPlayCardInfo != null) {
            zAreEqual = Intrinsics.areEqual(feedDirectPlayCardInfo.isLandScape(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = ViewCompat.MEASURED_STATE_MASK;
        if (zAreEqual) {
            C1675280taV c1675280taV = this.a;
            if (c1675280taV != null) {
                c1675280taV.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ColorUtil.getColorWithAlpha(0.34f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)}), true);
                c1675280taV.LIZIZ(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ColorUtil.getColorWithAlpha(0.34f, ViewCompat.MEASURED_STATE_MASK), ColorUtil.getColorWithAlpha(0.0f, ViewCompat.MEASURED_STATE_MASK)}), false);
                return;
            }
            return;
        }
        if (pair == null) {
            C1676310tcA.LJIJJ(this.a);
            return;
        }
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        if (iIntValue != -16777216) {
            if (FeedDirectPlayGameUiConfigSettings.LIZ().LJJIJ()) {
                Drawable drawableLJIIJ = C1676310tcA.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FeedDirectPlayGameUiConfigSettings.LIZ().LJJIIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1676310tcA.LJIIIZ(iIntValue, FeedDirectPlayGameUiConfigSettings.LIZ().LJJIIJZLJL()), CollectionsKt___CollectionsKt.toFloatArray(FeedDirectPlayGameUiConfigSettings.LIZ().LJJIIZI()));
                if (FeedDirectPlayGameUiConfigSettings.LIZ().LJJIJLIJ()) {
                    try {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJJIJIIJIL());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPresenter", "updateGradientColors", "java/lang/Exception", ProfileManager.VERSION);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                    }
                    drawableArr2 = new Drawable[]{drawableLJIIJ, C1676310tcA.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FeedDirectPlayGameUiConfigSettings.LIZ().LJJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1676310tcA.LJIIIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, FeedDirectPlayGameUiConfigSettings.LIZ().LJJIJIIJI()), CollectionsKt___CollectionsKt.toFloatArray(FeedDirectPlayGameUiConfigSettings.LIZ().LJJIJL()))};
                } else {
                    drawableArr2 = new Drawable[]{drawableLJIIJ};
                }
                C1675280taV c1675280taV2 = this.a;
                if (c1675280taV2 != null) {
                    c1675280taV2.LIZIZ(new LayerDrawable(drawableArr2), true);
                }
            } else {
                C1676310tcA.LJIIZILJ(null, "no need to show top cal mask");
            }
        }
        if (iIntValue2 != -16777216) {
            if (FeedDirectPlayGameUiConfigSettings.LIZ().LJ()) {
                Drawable drawableLJIIJ2 = C1676310tcA.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FeedDirectPlayGameUiConfigSettings.LIZ().LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1676310tcA.LJIIIZ(iIntValue, FeedDirectPlayGameUiConfigSettings.LIZ().LIZIZ()), CollectionsKt___CollectionsKt.toFloatArray(FeedDirectPlayGameUiConfigSettings.LIZ().LIZLLL()));
                if (FeedDirectPlayGameUiConfigSettings.LIZ().LJIIIZ()) {
                    try {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(FeedDirectPlayGameUiConfigSettings.LIZ().LJI());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPresenter", "updateGradientColors", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    drawableArr = new Drawable[]{drawableLJIIJ2, C1676310tcA.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FeedDirectPlayGameUiConfigSettings.LIZ().LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1676310tcA.LJIIIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, FeedDirectPlayGameUiConfigSettings.LIZ().LJFF()), CollectionsKt___CollectionsKt.toFloatArray(FeedDirectPlayGameUiConfigSettings.LIZ().LJIIIIZZ()))};
                } else {
                    drawableArr = new Drawable[]{drawableLJIIJ2};
                }
                C1675280taV c1675280taV3 = this.a;
                if (c1675280taV3 != null) {
                    c1675280taV3.LIZIZ(new LayerDrawable(drawableArr), false);
                    return;
                }
                return;
            }
            C1676310tcA.LJIIZILJ(null, "no need to show bottom cal mask");
        }
    }

    public final void a0(View view, boolean z) {
        ViewParent parent;
        do {
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                view = viewGroup;
                if (viewGroup != null) {
                    viewGroup.setClipChildren(z);
                    viewGroup.setClipToPadding(z);
                    view = viewGroup;
                }
            } else {
                view = null;
            }
            if (Intrinsics.areEqual(view, this.i)) {
                return;
            }
        } while (view != null);
    }
}
