package X;

import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListConfig;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.challenge.ui.HottestChallengeDetailDouyinAwemeListProvider;
import com.ss.android.ugc.aweme.challenge.ui.LatestChallengeDetailDouyinAwemeListProvider;
import com.ss.android.ugc.aweme.challenge.ui.SimilarChallengeFragment;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330900kd3 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0kd4, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0kd5, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment] */
    public static AmeBaseFragment LIZ(String str, Challenge challenge, ChallengeDetailParam challengeDetailParam, final ViewPager viewPager, final Function2 onDetailAwemeListLoad) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(onDetailAwemeListLoad, "onDetailAwemeListLoad");
        if (str != null && challenge != null && challengeDetailParam != null) {
            int iHashCode = str.hashCode();
            String str4 = "";
            if (iHashCode != 103501) {
                if (iHashCode != 108960) {
                    if (iHashCode == 2093667819 && str.equals("similar")) {
                        final SimilarChallengeFragment similarChallengeFragment = new SimilarChallengeFragment();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("challenge", challenge);
                        similarChallengeFragment.setArguments(bundle);
                        similarChallengeFragment.j = new InterfaceC1331770keS() { // from class: X.0kd8
                            @Override // X.InterfaceC1331770keS
                            public final /* synthetic */ void onFirstLoadCount(int i) {
                            }

                            @Override // X.InterfaceC1331770keS
                            public final void onLoadResult(boolean z, int i) {
                                int top;
                                Function2<Boolean, Integer, Unit> function2 = onDetailAwemeListLoad;
                                if (function2 != null) {
                                    function2.invoke(Boolean.valueOf(z), Integer.valueOf(i));
                                }
                                if (i != 1 && i != 2) {
                                    return;
                                }
                                int screenHeight = UIUtils.getScreenHeight(similarChallengeFragment.getContext());
                                ViewPager viewPager2 = viewPager;
                                if (viewPager2 != null) {
                                    top = viewPager2.getTop();
                                } else {
                                    top = 0;
                                }
                                int i2 = screenHeight - top;
                                if (i2 >= C08SH.LIZ(224)) {
                                    similarChallengeFragment.xV(i2);
                                } else {
                                    similarChallengeFragment.xV(C08SH.LIZ(224));
                                }
                            }
                        };
                        return similarChallengeFragment;
                    }
                    return null;
                }
                if (str.equals("new")) {
                    String cid = challenge.getCid();
                    if (cid == null) {
                        cid = "";
                    }
                    DetailAwemeListConfig detailAwemeListConfig = new DetailAwemeListConfig();
                    detailAwemeListConfig.isInDialog = false;
                    boolean zIsHashTag = challengeDetailParam.isHashTag();
                    if (!challengeDetailParam.isHashTag()) {
                        str3 = "";
                    } else {
                        str3 = cid;
                    }
                    String enterFrom = challengeDetailParam.getEnterFrom();
                    String processId = challengeDetailParam.getProcessId();
                    final ?? r2 = new C1330450kcK() { // from class: X.0kd5
                        public static final /* synthetic */ int V = 0;
                        public String U = "最新";

                        @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1330760kcp
                        public final boolean Ul() {
                            return false;
                        }

                        @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/challenge/ui/LatestChallengeDetailAwemeListFragment";
                        }

                        @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "LatestChallengeDetailAwemeListFragment";
                        }

                        @Override // X.C1330450kcK, X.InterfaceC1330880kd1
                        public final String getTitle() {
                            return this.U;
                        }

                        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
                        public final C1331690keK FV() {
                            String mEventLabel = this.e;
                            Intrinsics.checkNotNullExpressionValue(mEventLabel, "mEventLabel");
                            DetailAwemeListFragment.DetailAwemeListProvider mProvider = this.M;
                            Intrinsics.checkNotNullExpressionValue(mProvider, "mProvider");
                            return new C1331720keN(mEventLabel, this, this, mProvider, this.o);
                        }

                        @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
                        public final DetailAwemeListFragment.DetailAwemeListProvider vV() {
                            DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
                            if (detailAwemeListProvider == null) {
                                return new LatestChallengeDetailDouyinAwemeListProvider(PV());
                            }
                            Intrinsics.checkNotNull(detailAwemeListProvider);
                            return detailAwemeListProvider;
                        }

                        @Override // X.C1330450kcK, X.InterfaceC1330880kd1
                        public final void setTitle(String str5) {
                            this.U = str5;
                        }

                        @Override // X.C1330450kcK
                        public final void OV(SmartRoute smartRoute) {
                            if (smartRoute != null) {
                                smartRoute.withParam("challenge_tab_name", "new");
                            }
                        }
                    };
                    Bundle bundle2 = new Bundle();
                    bundle2.putSerializable("detail_config", detailAwemeListConfig);
                    bundle2.putInt("detail_aweme_list_type", 2);
                    bundle2.putString("event_label", "challenge");
                    bundle2.putString("detail_id", cid);
                    bundle2.putSerializable("challenge_detail_param", challengeDetailParam);
                    bundle2.putBoolean("extra_challenge_is_hashtag", zIsHashTag);
                    bundle2.putString("extra_challenge_hashtag_name", str3);
                    if (enterFrom == null) {
                        enterFrom = "";
                    }
                    bundle2.putString("detail_aweme_from", enterFrom);
                    if (processId != null) {
                        str4 = processId;
                    }
                    bundle2.putString("process_id", str4);
                    r2.setArguments(bundle2);
                    r2.v = new InterfaceC1331770keS() { // from class: X.0kd7
                        @Override // X.InterfaceC1331770keS
                        public final /* synthetic */ void onFirstLoadCount(int i) {
                        }

                        @Override // X.InterfaceC1331770keS
                        public final void onLoadResult(boolean z, int i) {
                            int top;
                            Function2<Boolean, Integer, Unit> function2 = onDetailAwemeListLoad;
                            if (function2 != null) {
                                function2.invoke(Boolean.valueOf(z), Integer.valueOf(i));
                            }
                            if (i != 1 && i != 2) {
                                return;
                            }
                            int screenHeight = UIUtils.getScreenHeight(r2.getContext());
                            ViewPager viewPager2 = viewPager;
                            if (viewPager2 != null) {
                                top = viewPager2.getTop();
                            } else {
                                top = 0;
                            }
                            int i2 = screenHeight - top;
                            if (i2 >= C08SH.LIZ(224)) {
                                r2.JV(i2);
                            } else {
                                r2.JV(C08SH.LIZ(224));
                            }
                        }
                    };
                    r2.E = true;
                    return r2;
                }
                return null;
            }
            if (str.equals("hot")) {
                String cid2 = challenge.getCid();
                if (cid2 == null) {
                    cid2 = "";
                }
                DetailAwemeListConfig detailAwemeListConfig2 = new DetailAwemeListConfig();
                detailAwemeListConfig2.isInDialog = false;
                boolean zIsHashTag2 = challengeDetailParam.isHashTag();
                if (!challengeDetailParam.isHashTag()) {
                    str2 = "";
                } else {
                    str2 = cid2;
                }
                String enterFrom2 = challengeDetailParam.getEnterFrom();
                String processId2 = challengeDetailParam.getProcessId();
                final ?? r22 = new C1330450kcK() { // from class: X.0kd4
                    public static final /* synthetic */ int V = 0;
                    public String U = "最热";

                    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1330760kcp
                    public final boolean Ul() {
                        return false;
                    }

                    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/challenge/ui/HottestChallengeDetailAwemeListFragment";
                    }

                    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "HottestChallengeDetailAwemeListFragment";
                    }

                    @Override // X.C1330450kcK, X.InterfaceC1330880kd1
                    public final String getTitle() {
                        return this.U;
                    }

                    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
                    public final C1331690keK FV() {
                        String mEventLabel = this.e;
                        Intrinsics.checkNotNullExpressionValue(mEventLabel, "mEventLabel");
                        DetailAwemeListFragment.DetailAwemeListProvider mProvider = this.M;
                        Intrinsics.checkNotNullExpressionValue(mProvider, "mProvider");
                        return new C1331720keN(mEventLabel, this, this, mProvider, this.o);
                    }

                    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
                    public final DetailAwemeListFragment.DetailAwemeListProvider vV() {
                        DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
                        if (detailAwemeListProvider == null) {
                            return new HottestChallengeDetailDouyinAwemeListProvider(PV());
                        }
                        Intrinsics.checkNotNull(detailAwemeListProvider);
                        return detailAwemeListProvider;
                    }

                    @Override // X.C1330450kcK, X.InterfaceC1330880kd1
                    public final void setTitle(String str5) {
                        this.U = str5;
                    }

                    @Override // X.C1330450kcK
                    public final void OV(SmartRoute smartRoute) {
                        if (smartRoute != null) {
                            smartRoute.withParam("challenge_tab_name", "hot");
                        }
                    }
                };
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("detail_config", detailAwemeListConfig2);
                bundle3.putInt("detail_aweme_list_type", 2);
                bundle3.putString("event_label", "challenge");
                bundle3.putString("detail_id", cid2);
                bundle3.putSerializable("challenge_detail_param", challengeDetailParam);
                bundle3.putBoolean("extra_challenge_is_hashtag", zIsHashTag2);
                bundle3.putString("extra_challenge_hashtag_name", str2);
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                bundle3.putString("detail_aweme_from", enterFrom2);
                if (processId2 != null) {
                    str4 = processId2;
                }
                bundle3.putString("process_id", str4);
                r22.setArguments(bundle3);
                r22.v = new InterfaceC1331770keS() { // from class: X.0kd6
                    @Override // X.InterfaceC1331770keS
                    public final /* synthetic */ void onFirstLoadCount(int i) {
                    }

                    @Override // X.InterfaceC1331770keS
                    public final void onLoadResult(boolean z, int i) {
                        int top;
                        Function2<Boolean, Integer, Unit> function2 = onDetailAwemeListLoad;
                        if (function2 != null) {
                            function2.invoke(Boolean.valueOf(z), Integer.valueOf(i));
                        }
                        if (i != 1 && i != 2) {
                            return;
                        }
                        int screenHeight = UIUtils.getScreenHeight(r22.getContext());
                        ViewPager viewPager2 = viewPager;
                        if (viewPager2 != null) {
                            top = viewPager2.getTop();
                        } else {
                            top = 0;
                        }
                        int i2 = screenHeight - top;
                        if (i2 >= C08SH.LIZ(224)) {
                            r22.JV(i2);
                        } else {
                            r22.JV(C08SH.LIZ(224));
                        }
                    }
                };
                r22.E = true;
                return r22;
            }
            return null;
        }
        return null;
    }
}
