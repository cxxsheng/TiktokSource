package X;

import Y.AObjectS160S0100000_22;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.experiment.SearchAdFeedBottomBarSyncShow;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SuggestWordsData;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.0alI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951610alI extends BaseAdFeedComponent {
    public final String A;
    public volatile String B;
    public FeedItemFragmentVM C;
    public C951700alR D;
    public C951700alR E;
    public final AObjectS160S0100000_22 F;
    public final AObjectS160S0100000_22 G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public volatile Object f2754J;
    public final Object K;
    public final AObjectS160S0100000_22 L;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FEED_BOTTOM_SEARCH_BAR;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        FeedItemFragmentVM feedItemFragmentVM = this.C;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.P5.removeObserver(this.G);
        }
        C951700alR c951700alR = this.E;
        if (c951700alR != null) {
            c951700alR.a.removeObserver(this.F);
            c951700alR.f = 0;
        }
    }

    public final void LJJLIL() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJJLIIIJLLLLLLLZ() && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchWordsSugSeconds() != -1) {
            LJJLIIIJJIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<C1674810tZk> c1673830tYA;
        super.LJJJJLI();
        this.B = "";
        this.H = false;
        this.I = false;
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.h) != null) {
            c1673830tYA.removeObserver(this.L);
        }
        EventBusWrapper.unregister(this);
        InterfaceC951640alL interfaceC951640alLLIZIZ = C951380akv.LIZIZ();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        interfaceC951640alLLIZIZ.LIZJ(awemeRawAdLIZIZ);
        C951380akv.LIZIZ().LIZ();
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        if (awemeRawAdLIZIZ.isHardAd() && !awemeRawAdLIZIZ.isDoubleStock() && awemeRawAdLIZIZ.getSystemOrigin() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        FeedItemFragmentVM feedItemFragmentVM;
        C951700alR c951700alR;
        FragmentActivity activity;
        super.LJJIJLIJ();
        this.I = false;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C951700alR c951700alR2 = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
            } else {
                feedItemFragmentVM = null;
            }
            this.C = feedItemFragmentVM;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c951700alR = (C951700alR) viewModelProviderLIZ2.get(C951700alR.class);
            } else {
                c951700alR = null;
            }
            this.D = c951700alR;
            Fragment fragment2 = this.a.getFragment();
            if (fragment2 != null && (activity = fragment2.getActivity()) != null) {
                ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(activity, null, true);
                if (viewModelProviderLIZIZ != null) {
                    c951700alR2 = (C951700alR) viewModelProviderLIZIZ.get(C951700alR.class);
                }
                this.E = c951700alR2;
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.C;
            if (feedItemFragmentVM2 != null) {
                feedItemFragmentVM2.P5.observe(fragment, this.G);
            }
            C951700alR c951700alR3 = this.E;
            if (c951700alR3 != null) {
                c951700alR3.a.observe(fragment, this.F);
            }
        }
        LJJLIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0alH] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        Integer numValueOf;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        SuggestWordsData suggestWordsData;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<C1674810tZk> c1673830tYA;
        AwemeRawAd awemeRawAdLIZIZ3;
        super.LJJJJJL();
        this.H = true;
        EventBusWrapper.register(this);
        Aweme aweme2 = this.a.getAweme();
        AwemeRawAd awemeRawAdLIZIZ4 = null;
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getSearchWordsSugSeconds());
        } else {
            numValueOf = null;
        }
        if ((numValueOf == null || numValueOf.intValue() <= 0) && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (suggestWordsData = searchAdData.getSuggestWordsData()) != null && Intrinsics.areEqual(suggestWordsData.getNewReq(), Boolean.TRUE) && ((Boolean) SearchAdFeedBottomBarSyncShow.LIZ.getValue()).booleanValue()) {
            synchronized (this) {
                if (!this.I && !LJJLIIIJLLLLLLLZ()) {
                    C951620alJ.LIZ(3, this.a.getContext());
                    this.I = true;
                }
            }
        } else {
            Fragment fragment = this.a.getFragment();
            if (fragment != null && (adFeedPlayerVM = this.d) != null && (c1673830tYA = adFeedPlayerVM.h) != null) {
                c1673830tYA.observe(fragment, this.L, false);
            }
        }
        if (this.B.length() == 0) {
            LJJLIL();
        }
        InterfaceC951640alL interfaceC951640alLLIZIZ = C951380akv.LIZIZ();
        Aweme aweme3 = this.a.getAweme();
        if (aweme3 != null) {
            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3);
        } else {
            awemeRawAdLIZIZ2 = null;
        }
        interfaceC951640alLLIZIZ.LIZLLL(awemeRawAdLIZIZ2);
        InterfaceC951640alL interfaceC951640alLLIZIZ2 = C951380akv.LIZIZ();
        Aweme aweme4 = this.a.getAweme();
        if (aweme4 != null) {
            awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4);
        }
        interfaceC951640alLLIZIZ2.LIZIZ(awemeRawAdLIZIZ4, new InterfaceC914670Zni() { // from class: X.0alH
            /* JADX WARN: Removed duplicated region for block: B:53:0x00ae A[Catch: all -> 0x0153, TryCatch #0 {, blocks: (B:6:0x0009, B:8:0x0012, B:10:0x0018, B:12:0x001e, B:14:0x0024, B:16:0x002c, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:24:0x0046, B:26:0x004c, B:27:0x0050, B:32:0x005b, B:34:0x005f, B:36:0x0064, B:38:0x006c, B:40:0x0072, B:42:0x0078, B:44:0x0080, B:45:0x0084, B:46:0x0091, B:48:0x009a, B:49:0x009e, B:51:0x00a6, B:52:0x00a8, B:53:0x00ae, B:55:0x00cd, B:56:0x00d3, B:58:0x00e2, B:59:0x00e6, B:61:0x00f4, B:62:0x00f6, B:64:0x00fd, B:66:0x011e, B:68:0x0124, B:69:0x0128, B:71:0x0136, B:77:0x0145, B:79:0x0149, B:80:0x014b), top: B:86:0x0009 }] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00fd A[Catch: all -> 0x0153, TryCatch #0 {, blocks: (B:6:0x0009, B:8:0x0012, B:10:0x0018, B:12:0x001e, B:14:0x0024, B:16:0x002c, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:24:0x0046, B:26:0x004c, B:27:0x0050, B:32:0x005b, B:34:0x005f, B:36:0x0064, B:38:0x006c, B:40:0x0072, B:42:0x0078, B:44:0x0080, B:45:0x0084, B:46:0x0091, B:48:0x009a, B:49:0x009e, B:51:0x00a6, B:52:0x00a8, B:53:0x00ae, B:55:0x00cd, B:56:0x00d3, B:58:0x00e2, B:59:0x00e6, B:61:0x00f4, B:62:0x00f6, B:64:0x00fd, B:66:0x011e, B:68:0x0124, B:69:0x0128, B:71:0x0136, B:77:0x0145, B:79:0x0149, B:80:0x014b), top: B:86:0x0009 }] */
            @Override // X.InterfaceC914670Zni
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(boolean r13, java.lang.String r14) {
                /*
                    Method dump skipped, instructions count: 342
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C951600alH.onResult(boolean, java.lang.String):void");
            }
        });
    }

    public final boolean LJJLIIIJLJLI() {
        SuggestWordResponse suggestWordResponse;
        Object next;
        String string;
        String groupId;
        List<Word> listLIZLLL;
        Word word;
        WordsExtraInfo wordsExtraInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        Object obj = this.f2754J;
        String word2 = null;
        if (obj instanceof SuggestWordResponse) {
            suggestWordResponse = (SuggestWordResponse) obj;
        } else {
            suggestWordResponse = null;
        }
        if (suggestWordResponse == null || CollectionUtils.isEmpty(suggestWordResponse.LIZ())) {
            return false;
        }
        List<TypeWords> listLIZ = suggestWordResponse.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TypeWords) next).getType(), "feed_bar")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TypeWords typeWords = (TypeWords) next;
            if (typeWords != null) {
                Aweme aweme = this.a.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                    string = creativeId.toString();
                } else {
                    string = null;
                }
                TypeWordsParams typeWordsParamsLIZ = typeWords.LIZ();
                if (typeWordsParamsLIZ != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
                    groupId = wordsExtraInfo.getGroupId();
                } else {
                    groupId = null;
                }
                if (Intrinsics.areEqual(string, groupId) && (listLIZLLL = typeWords.LIZLLL()) != null && (word = (Word) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, 0)) != null) {
                    word2 = word.getWord();
                }
            }
        }
        return StringExtKt.isNotNullOrEmpty(word2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C951610alI(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = "AdBottomSearchBar";
        this.B = "";
        this.F = new AObjectS160S0100000_22(this, 213);
        this.G = new AObjectS160S0100000_22(this, 214);
        this.K = new Object();
        this.L = new AObjectS160S0100000_22(this, 215);
    }

    public final void LJJLIIIJJIZ(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        C951700alR c951700alR;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme = this.a.getAweme();
        String creativeIdStr = null;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
        }
        int i = 0;
        if (Intrinsics.areEqual(this.B, creativeIdStr)) {
            if (this.f2754J != null && (c951700alR = this.D) != null) {
                if (c951700alR.f == 4) {
                    C951700alR c951700alR2 = this.E;
                    if (c951700alR2 != null) {
                        i = c951700alR2.f;
                    }
                    c951700alR.f = i;
                }
                QArchLiveData<Object> qArchLiveData = c951700alR.b;
                if (qArchLiveData != null) {
                    qArchLiveData.setValue(this.f2754J);
                    return;
                }
                return;
            }
            return;
        }
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getSearchAfterPushingEnable() == 1) {
            String strLJJLIIIJL = LJJLIIIJL(awemeRawAdLIZIZ);
            C951700alR c951700alR3 = this.D;
            if (c951700alR3 != null) {
                C951700alR c951700alR4 = this.E;
                if (c951700alR4 != null) {
                    i = c951700alR4.f;
                }
                c951700alR3.f = i;
            }
            LJJLIIJ(strLJJLIIIJL, awemeRawAdLIZIZ.getCreativeIdStr(), z);
        }
    }

    public final String LJJLIIIJL(AwemeRawAd awemeRawAd) {
        String aid;
        String desc;
        AnchorInfo anchorInfo;
        User author;
        String strValueOf = String.valueOf(awemeRawAd.getCustomerId());
        String videoId = awemeRawAd.getVideoId();
        String str = "";
        if (videoId == null) {
            videoId = "";
        }
        String strValueOf2 = String.valueOf(awemeRawAd.pricingType);
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("customer_id", strValueOf);
        pairArr[1] = TuplesKt.to("video_id", videoId);
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[2] = TuplesKt.to("aweme_id", aid);
        pairArr[3] = TuplesKt.to("c_id", awemeRawAd.getCreativeIdStr());
        pairArr[4] = TuplesKt.to("channel_id", "94349584030");
        pairArr[5] = TuplesKt.to("pricing_type", strValueOf2);
        Aweme aweme2 = this.a.getAweme();
        String nickname = null;
        if (aweme2 != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        pairArr[6] = TuplesKt.to("ad_title", desc);
        Aweme aweme3 = this.a.getAweme();
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        pairArr[7] = TuplesKt.to("nickname", nickname);
        pairArr[8] = TuplesKt.to("ad_source_type", Integer.valueOf(awemeRawAd.getAdSourceType()));
        pairArr[9] = TuplesKt.to("is_double_stock", Integer.valueOf(awemeRawAd.isDoubleStock() ? 1 : 0));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Aweme aweme4 = this.a.getAweme();
        if (aweme4 != null && (anchorInfo = aweme4.getAnchorInfo()) != null) {
            mapMutableMapOf.put("anchor_type", anchorInfo.getType());
            if (StringExtKt.isNotNullOrEmpty(anchorInfo.getTitle())) {
                mapMutableMapOf.put("anchor_title", anchorInfo.getTitle());
            }
            try {
                String extra = anchorInfo.getExtra();
                if (extra == null) {
                    extra = "";
                }
                Object objNextValue = new JSONTokener(extra).nextValue();
                if (objNextValue instanceof JSONObject) {
                    String strOptString = ((JSONObject) objNextValue).optString(MiPushMessage.KEY_TITLE);
                    if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                        mapMutableMapOf.put("anchor_extra_title", strOptString);
                    }
                }
                String logExtra = anchorInfo.getLogExtra();
                if (logExtra != null) {
                    str = logExtra;
                }
                Object objNextValue2 = new JSONTokener(str).nextValue();
                if (objNextValue2 instanceof JSONObject) {
                    String strOptString2 = ((JSONObject) objNextValue2).optString("anchor_title");
                    if (StringExtKt.isNotNullOrEmpty(strOptString2)) {
                        mapMutableMapOf.put("anchor_log_extra", strOptString2);
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.bo.adf15", "cpen2p", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapMutableMapOf));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(java.lang.String r6, final java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            boolean r0 = r5.H
            if (r0 != 0) goto Lb
            boolean r0 = r5.LJJLIIIJLLLLLLLZ()
            if (r0 != 0) goto Lb
            return
        Lb:
            r3 = 0
            if (r8 != 0) goto Lb3
            X.146D r0 = r5.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.commercialize.model.SearchData r0 = r0.getSearchAdData()
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.commercialize.model.SuggestWordsData r0 = r0.getSuggestWordsData()
            if (r0 == 0) goto Lb3
            java.lang.Boolean r1 = r0.getNewReq()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb3
            r4 = 1
        L35:
            X.146D r0 = r5.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.commercialize.model.SearchData r0 = r0.getSearchAdData()
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.commercialize.model.SuggestWordsData r0 = r0.getSuggestWordsData()
            if (r0 == 0) goto Lb1
            java.lang.Boolean r1 = r0.getNewReq()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L59:
            r2 = 3
            if (r0 == 0) goto L76
            if (r4 != 0) goto L76
            java.lang.String r0 = r5.B
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L75
            X.146D r1 = r5.a
            r0 = 0
            android.os.Handler r1 = r1.LJIIIIZZ(r3, r0)
            X.0alF r0 = new X.0alF
            r0.<init>()
            r1.post(r0)
        L75:
            return
        L76:
            X.0alR r1 = r5.D
            if (r1 == 0) goto La5
            int r0 = r1.f
            if (r0 != r2) goto L9d
            java.lang.String r1 = "90340"
        L80:
            java.lang.Class<com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService> r0 = com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r0 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService r0 = (com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService) r0
            if (r0 == 0) goto L75
            bolts.Task r1 = r0.getAdSuggestWords(r1, r6, r7)
            if (r1 == 0) goto L75
            X.0alN r0 = new X.0alN
            r0.<init>()
            r1.continueWith(r0)
            return
        L9d:
            int r1 = r1.f
            r0 = 4
            if (r1 != r0) goto La5
            java.lang.String r1 = "90342"
            goto L80
        La5:
            boolean r0 = r5.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto Lae
            java.lang.String r1 = "90343"
            goto L80
        Lae:
            java.lang.String r1 = "90341"
            goto L80
        Lb1:
            r0 = 0
            goto L59
        Lb3:
            r4 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C951610alI.LJJLIIJ(java.lang.String, java.lang.String, boolean):void");
    }
}
