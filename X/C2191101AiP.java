package X;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.utils.TabShowMethod;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191101AiP extends C2191121AiR implements InterfaceC2191151AiU {
    public C2192911AlK c;
    public C2192731Al2 d;
    public final MutableLiveData<Pair<DspScene, List<C2191111AiQ>>> e;
    public final MutableLiveData<Pair<Integer, Boolean>> f;
    public final MutableLiveData<List<Integer>> g;
    public final MutableLiveData<List<C1383440lzn>> h;
    public final MutableLiveData<Integer> i;
    public final MutableLiveData<Integer> j;
    public final ArrayList<TabInfo> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f4586m;
    public final C0WCV n;
    public final C1364650lVU o;

    @Override // X.C2191121AiR
    public final void LIZLLL() {
        ThreadUtils.LIZ(this.n);
        C2192731Al2 c2192731Al2 = this.d;
        if (c2192731Al2 != null) {
            c2192731Al2.LJII(this.o);
        }
        C2192911AlK c2192911AlK = this.c;
        if (c2192911AlK != null) {
            c2192911AlK.LJII(this.o);
        }
        this.k.clear();
    }

    public final TabInfo LJ() {
        Integer num = this.f4586m;
        if (num != null) {
            num.intValue();
            ArrayList<TabInfo> arrayList = this.k;
            Integer num2 = this.f4586m;
            Intrinsics.checkNotNull(num2);
            return (TabInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, num2.intValue());
        }
        return null;
    }

    @Override // X.InterfaceC2191151AiU
    public final int LIZ() {
        TabInfo tabInfo = TabInfo.DSP_GUESS_LIKE;
        Integer numLJFF = LJFF(tabInfo);
        if (numLJFF != null) {
            return numLJFF.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Please ensure define main tab ");
        sb.append(tabInfo);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final void LJI() {
        DspPlaylist dspPlaylistLJIILJJIL;
        C2189241AfP c2189241AfPLJIIJJI;
        PlaybackState playbackStateLIZ;
        Integer num;
        String str;
        C2192911AlK c2192911AlK = this.c;
        C2192731Al2 c2192731Al2 = this.d;
        Intrinsics.checkNotNull(c2192731Al2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.controller.SubPlayerController");
        AbstractC2194381Anh abstractC2194381AnhLIZIZ = C1362890lSe.LIZIZ(c2192911AlK, c2192731Al2);
        TabInfo tabInfo = null;
        if (abstractC2194381AnhLIZIZ != null && (dspPlaylistLJIILJJIL = abstractC2194381AnhLIZIZ.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILJJIL.LJIIJJI()) != null) {
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            if (!c2189241AfP.LIZJ(c2189241AfPLJIIJJI) && !C2189241AfP.LJIIJ.LIZJ(c2189241AfPLJIIJJI)) {
                C2192731Al2 c2192731Al22 = this.d;
                if (c2192731Al22 != null) {
                    playbackStateLIZ = c2192731Al22.LIZ();
                } else {
                    return;
                }
            } else {
                C2192911AlK c2192911AlK2 = this.c;
                if (c2192911AlK2 != null) {
                    playbackStateLIZ = c2192911AlK2.LIZ();
                } else {
                    return;
                }
            }
            if (playbackStateLIZ != null && (num = this.f4586m) != null) {
                int iIntValue = num.intValue();
                if (iIntValue == LIZ()) {
                    str = "soundwave_white.json";
                } else {
                    str = C2191131AiS.LIZ;
                }
                TabInfo.Companion.getClass();
                String str2 = c2189241AfPLJIIJJI.LIZ;
                if (!Intrinsics.areEqual(str2, c2189241AfP.LIZ) && !Intrinsics.areEqual(str2, C2189241AfP.LJIIJ.LIZ)) {
                    if (!Intrinsics.areEqual(str2, C2189241AfP.LIZLLL.LIZ) && !Intrinsics.areEqual(str2, C2189241AfP.LJ.LIZ)) {
                        if (Intrinsics.areEqual(str2, C2189241AfP.LJFF.LIZ)) {
                            tabInfo = TabInfo.DSP_OTHER_COLLECTION;
                        }
                    } else {
                        tabInfo = TabInfo.DSP_MY_COLLECTION;
                    }
                } else {
                    tabInfo = TabInfo.DSP_GUESS_LIKE;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<TabInfo> it = this.k.iterator();
                int i = 0;
                while (it.hasNext()) {
                    TabInfo next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    boolean z = true;
                    if (next == tabInfo) {
                        if (i == iIntValue) {
                            arrayList.add(new C1383440lzn(str, false, false));
                        } else {
                            if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_STOPPED) {
                                z = false;
                            }
                            arrayList.add(new C1383440lzn(str, z, playbackStateLIZ.isPlayingState()));
                        }
                    } else {
                        arrayList.add(new C1383440lzn(str, false, false));
                    }
                    i = i2;
                }
                this.h.postValue(arrayList);
            }
        }
    }

    public final Integer LJFF(TabInfo tabInfo) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Iterator<TabInfo> it = this.k.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() == tabInfo) {
                if (i != -1) {
                    return Integer.valueOf(i);
                }
                return null;
            }
            i++;
        }
        return null;
    }

    @Override // X.C2191121AiR
    public final void LIZIZ(C2191251Aie params) {
        C2192731Al2 c2192731Al2;
        C2192911AlK c2192911AlK;
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
        MDPageKey mDPageKey = params.LIZ;
        if (mDPageKey != null) {
            C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
            C2192911AlK c2192911AlK2 = null;
            if (c2191221AibLIZLLL != null && (c2192731Al2 = c2191221AibLIZLLL.LIZIZ) != null) {
                c2192731Al2.LJIJ(this.o);
            } else {
                c2192731Al2 = null;
            }
            this.d = c2192731Al2;
            C2191221Aib c2191221AibLIZLLL2 = C2191621AjF.LIZLLL(mDPageKey);
            if (c2191221AibLIZLLL2 != null && (c2192911AlK = c2191221AibLIZLLL2.LIZ) != null) {
                c2192911AlK.LJIJ(this.o);
                c2192911AlK2 = c2192911AlK;
            }
            this.c = c2192911AlK2;
        }
        TabInfo tabInfo = params.LIZIZ;
        if (tabInfo == null) {
            tabInfo = TabInfo.DSP_GUESS_LIKE;
        }
        Integer numLJFF = LJFF(tabInfo);
        if (numLJFF != null) {
            int iIntValue = numLJFF.intValue();
            this.f4586m = Integer.valueOf(iIntValue);
            this.f.setValue(new Pair<>(Integer.valueOf(iIntValue), Boolean.FALSE));
            if (iIntValue == 0) {
                LIZJ(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0WCV] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0lVU] */
    public C2191101AiP(C2190161Agt viewModel) {
        String strLJFF;
        String string;
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new ArrayList<>();
        this.n = new Runnable() { // from class: X.0WCV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    this.a.LJI();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.tab3.TabLogicCenter$mLottieChangeTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        };
        this.o = new InterfaceC2199061AvF() { // from class: X.0lVU
            @Override // X.InterfaceC2199061AvF
            public final void onBufferingUpdate(float f) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onCompletion() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChanged(long j) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChangedFast(long j) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepared() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onError(C2195581Apd errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onLoadStateChanged(LoadingState loadingState) {
                Intrinsics.checkNotNullParameter(loadingState, "loadingState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayableChanged(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayerInfoSet(IPlayable playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onSeekStateChanged(SeekState seekState) {
                Intrinsics.checkNotNullParameter(seekState, "seekState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackStateChanged(PlaybackState currentState) {
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                ThreadUtils.runOnUiThread(this.a.n);
            }
        };
        DspScene dspScene = DspScene.FULL_SONG;
        boolean z = viewModel.d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        ArrayList arrayList = new ArrayList();
        if (z) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11571d);
        } else if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11575b);
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115731);
        }
        TabInfo tabInfo = TabInfo.DSP_GUESS_LIKE;
        Intrinsics.checkNotNull(strLJFF);
        arrayList.add(new C2191111AiQ(tabInfo, strLJFF, layoutParams));
        if (z) {
            string = C817760Vvn.LJFF(R.string.__res_0x7f11571c);
        } else if (C2190121Agp.LIZ()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            String stringValue = SettingsManager.getInstance().getStringValue("music_app_display_name", "汽水");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            string = applicationContext.getString(R.string.__res_0x7f115733, stringValue);
        } else {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115732);
        }
        TabInfo tabInfo2 = TabInfo.DSP_MY_COLLECTION;
        Intrinsics.checkNotNull(string);
        arrayList.add(new C2191111AiQ(tabInfo2, string, layoutParams));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C2191111AiQ) it.next()).LIZ);
        }
        ArrayList<TabInfo> arrayList3 = this.k;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        this.e.setValue(new Pair<>(dspScene, arrayList));
    }

    @Override // X.C2191121AiR
    public final void LIZJ(int i) {
        int iIntValue;
        MDPageKey mDPageKey;
        C2189451Afk c2189451AfkLIZJ;
        TabShowMethod tabShowMethod;
        TabInfo tabInfo;
        String str;
        String eventLoggerName;
        C2192911AlK c2192911AlK;
        boolean z;
        Integer num = this.f4586m;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = i;
        }
        Integer numValueOf = Integer.valueOf(i);
        this.f4586m = numValueOf;
        if (numValueOf != null) {
            int iIntValue2 = numValueOf.intValue();
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.k, iIntValue2);
            if (orNull != null) {
                if (iIntValue2 == LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList = new ArrayList();
                if (z) {
                    Iterator<TabInfo> it = this.k.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        int i2 = R.color.__res_0x7f0607e3;
                        if (!zHasNext) {
                            break;
                        }
                        if (it.next() != orNull) {
                            i2 = R.color.__res_0x7f0607e4;
                        }
                        arrayList.add(Integer.valueOf(i2));
                    }
                    this.g.postValue(arrayList);
                    this.i.postValue(Integer.valueOf(R.color.__res_0x7f0607e3));
                    this.j.postValue(Integer.valueOf(R.color.__res_0x7f060095));
                } else {
                    Iterator<TabInfo> it2 = this.k.iterator();
                    while (true) {
                        boolean zHasNext2 = it2.hasNext();
                        int i3 = R.color.TextPrimary;
                        if (!zHasNext2) {
                            break;
                        }
                        if (it2.next() != orNull) {
                            i3 = R.color.__res_0x7f060198;
                        }
                        arrayList.add(Integer.valueOf(i3));
                    }
                    this.g.postValue(arrayList);
                    this.i.postValue(Integer.valueOf(R.color.TextPrimary));
                    this.j.postValue(Integer.valueOf(R.color.TextPrimary));
                }
            }
        }
        ThreadUtils.runOnUiThread(this.n);
        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.k, i);
        TabInfo tabInfo2 = TabInfo.DSP_GUESS_LIKE;
        if (orNull2 == tabInfo2 && (c2192911AlK = this.c) != null) {
            c2192911AlK.play(new C18RH("auto_play"));
        }
        if (i != iIntValue) {
            if (this.l == 1) {
                tabShowMethod = TabShowMethod.SLIDE;
            } else {
                tabShowMethod = TabShowMethod.CLICK_TAB;
            }
            TabInfo tabInfo3 = (TabInfo) CollectionsKt___CollectionsKt.getOrNull(this.k, iIntValue);
            if (tabInfo3 != null && (tabInfo = (TabInfo) CollectionsKt___CollectionsKt.getOrNull(this.k, i)) != null) {
                Intrinsics.checkNotNullParameter(tabShowMethod, "tabShowMethod");
                TabInfo tabInfo4 = TabInfo.DSP_OTHER_COLLECTION;
                if (tabInfo != tabInfo4 && tabInfo3 != tabInfo4) {
                    str = "my_music";
                } else {
                    str = "others_music";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page", str);
                String eventLoggerName2 = "dsp_recommend";
                if (tabInfo3 == tabInfo2) {
                    eventLoggerName = "dsp_recommend";
                } else {
                    eventLoggerName = tabInfo3.getEventLoggerName();
                }
                eventMapBuilderNewBuilder.appendParam("tab_name", eventLoggerName);
                if (tabInfo != tabInfo2) {
                    eventLoggerName2 = tabInfo.getEventLoggerName();
                }
                eventMapBuilderNewBuilder.appendParam("to_tab_name", eventLoggerName2);
                String strName = tabShowMethod.name();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                eventMapBuilderNewBuilder.appendParam("enter_method", lowerCase);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("change_dsp_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logChangeDspTab", "(Lcom/ss/android/ugc/aweme/dsp/TabInfo;Lcom/ss/android/ugc/aweme/dsp/TabInfo;Lcom/ss/android/ugc/aweme/dsp/common/utils/TabShowMethod;)V", "0");
            }
        }
        C2191251Aie c2191251Aie = this.b;
        if (c2191251Aie != null) {
            mDPageKey = c2191251Aie.LIZ;
        } else {
            mDPageKey = null;
        }
        TabInfo tabInfo5 = (TabInfo) CollectionsKt___CollectionsKt.getOrNull(this.k, i);
        if (mDPageKey != null && (c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey)) != null) {
            c2189451AfkLIZJ.LJFF = tabInfo5;
        }
    }
}
