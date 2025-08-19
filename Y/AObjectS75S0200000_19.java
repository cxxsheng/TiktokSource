package Y;

import X.C0VXN;
import X.C1043560d9b;
import X.C11A8;
import X.C1BD8;
import X.C774270UIs;
import X.C779120UaZ;
import X.C779130Uaa;
import X.C782180UfV;
import X.C791670Uuo;
import X.C817580VvV;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfChooseCancelUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS75S0200000_19 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
        }
    }

    public static final void onChanged$10(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        ((View) aObjectS75S0200000_19.l0).setSelected(Intrinsics.areEqual(obj, ((C791670Uuo) aObjectS75S0200000_19.l1).c));
    }

    public static final void onChanged$2(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        if (Intrinsics.areEqual(((FeedItemFragmentVM) aObjectS75S0200000_19.l0).b.getValue(), Boolean.TRUE)) {
            ((FeedBottomBaseRecWordPresenter) aObjectS75S0200000_19.l1).LJLILLLLZI(!Intrinsics.areEqual(obj, r2));
        }
    }

    public static final void onChanged$9(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        ((MutableLiveData) aObjectS75S0200000_19.l0).setValue(Integer.valueOf(((C782180UfV) aObjectS75S0200000_19.l1).Yk1()));
    }

    public static final void onChanged$3(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        int i;
        KeyboardState keyboardState = (KeyboardState) obj;
        if (keyboardState != null && ((i = C774270UIs.LIZ[keyboardState.ordinal()]) == 1 || i == 2)) {
            C1BD8 c1bd8 = (C1BD8) aObjectS75S0200000_19.l0;
            c1bd8.LIZ((View) aObjectS75S0200000_19.l1, c1bd8.getAweme(), -1);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$5(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null || C779130Uaa.LIZ[chatRoomState.ordinal()] != 1) {
            if (((FormatHalfTitleUI) aObjectS75S0200000_19.l0).setFullScreen) {
                ((ImageView) aObjectS75S0200000_19.l1).setVisibility(8);
            } else {
                ((ImageView) aObjectS75S0200000_19.l1).setVisibility(0);
            }
        }
    }

    public static final void onChanged$7(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS75S0200000_19.l0, R.string.__res_0x7f116f66).show();
            ((C11A8) aObjectS75S0200000_19.l1).LJJZ();
        } else {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS75S0200000_19.l0, R.string.__res_0x7f116f68).show();
            ((C11A8) aObjectS75S0200000_19.l1).LJJZZIII();
        }
    }

    public static final void onChanged$8(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        List list = (List) obj;
        if (list != null) {
            ShareUtilImpl.LJJJLIIL().LJIILL(((UserPandaFragment) aObjectS75S0200000_19.l0).getActivity(), ((UserPandaFragment) aObjectS75S0200000_19.l0).z, list, null);
            ((MutableLiveData) aObjectS75S0200000_19.l1).removeObserver(aObjectS75S0200000_19);
        }
    }

    public static final void onChanged$4(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        int i;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null) {
            i = -1;
        } else {
            i = C779120UaZ.LIZ[chatRoomState.ordinal()];
        }
        if (i == 1) {
            if (Intrinsics.areEqual(((FormatHalfChooseCancelUI) aObjectS75S0200000_19.l0).getFormatPlayServiceLogic().k.getValue(), Boolean.TRUE)) {
                ((View) aObjectS75S0200000_19.l1).setVisibility(0);
                return;
            } else {
                ((View) aObjectS75S0200000_19.l1).setVisibility(8);
                return;
            }
        }
        ((View) aObjectS75S0200000_19.l1).setVisibility(8);
    }

    public static final void onChanged$6(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS75S0200000_19.l0, R.string.__res_0x7f116f66).show();
            IProfileCardEntryView iProfileCardEntryView = (IProfileCardEntryView) aObjectS75S0200000_19.l1;
            if (iProfileCardEntryView != null) {
                iProfileCardEntryView.LJIIIZ(((FragmentActivity) aObjectS75S0200000_19.l0).getString(R.string.__res_0x7f116f63));
            }
            IProfileCardEntryView iProfileCardEntryView2 = (IProfileCardEntryView) aObjectS75S0200000_19.l1;
            if (iProfileCardEntryView2 != null) {
                iProfileCardEntryView2.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((FragmentActivity) aObjectS75S0200000_19.l0, R.color.__res_0x7f061607));
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast((FragmentActivity) aObjectS75S0200000_19.l0, R.string.__res_0x7f116f68).show();
        IProfileCardEntryView iProfileCardEntryView3 = (IProfileCardEntryView) aObjectS75S0200000_19.l1;
        if (iProfileCardEntryView3 != null) {
            iProfileCardEntryView3.LJIIIZ(((FragmentActivity) aObjectS75S0200000_19.l0).getString(R.string.__res_0x7f116f64));
        }
        IProfileCardEntryView iProfileCardEntryView4 = (IProfileCardEntryView) aObjectS75S0200000_19.l1;
        if (iProfileCardEntryView4 == null) {
            return;
        }
        iProfileCardEntryView4.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((FragmentActivity) aObjectS75S0200000_19.l0, R.color.__res_0x7f061606));
    }

    public static final void onChanged$1(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        String str;
        C0VXN c0vxn = (C0VXN) obj;
        String str2 = c0vxn.LIZ;
        CommentRoot<?> commentRoot = ((C1043560d9b) aObjectS75S0200000_19.l0).c;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str) && c0vxn.LIZIZ == 1) {
            int size = ((List) aObjectS75S0200000_19.l1).size();
            for (int i = 0; i < size; i++) {
                VideoAbstractSections videoAbstractSections = (VideoAbstractSections) ((List) aObjectS75S0200000_19.l1).get(i);
                if (c0vxn.LIZJ >= videoAbstractSections.getJumpTime() && c0vxn.LIZJ < videoAbstractSections.getEndTime()) {
                    Integer value = ((C1043560d9b) aObjectS75S0200000_19.l0).f.getValue();
                    if (value == null || value.intValue() != i) {
                        ((C1043560d9b) aObjectS75S0200000_19.l0).f.setValue(Integer.valueOf(i));
                        return;
                    }
                    return;
                }
            }
            Integer value2 = ((C1043560d9b) aObjectS75S0200000_19.l0).f.getValue();
            if (value2 != null && value2.intValue() == -1) {
                return;
            }
            ((C1043560d9b) aObjectS75S0200000_19.l0).f.setValue(-1);
        }
    }

    public static final void onChanged$0(AObjectS75S0200000_19 aObjectS75S0200000_19, Object obj) {
        boolean z;
        Challenge challengeSafe = ((ChallengeDetail) obj).getChallengeSafe();
        ((C817580VvV) aObjectS75S0200000_19.l0).f2354m = challengeSafe;
        SeriesStructV2 seriesStructV2 = challengeSafe.relatedSeriesSource;
        if (seriesStructV2 != null) {
            FrescoHelper.LJIIJJI(seriesStructV2.coverUrl, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS75S0200000_19.l1, R.id.rlg));
            String str = seriesStructV2.seriesName;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS75S0200000_19.l1, R.id.rlf);
                String string = ((View) aObjectS75S0200000_19.l1).getContext().getString(R.string.__res_0x7f117ae2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{seriesStructV2.seriesName}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView.setText(str2);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS75S0200000_19.l1, R.id.rlf)).setText(((View) aObjectS75S0200000_19.l1).getContext().getString(R.string.__res_0x7f117ae1));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS75S0200000_19.l1, R.id.rlh);
            ((C817580VvV) aObjectS75S0200000_19.l0).getClass();
            ArrayList arrayList = new ArrayList();
            List<SeriesContentStruct> list = seriesStructV2.seriesContentTypes;
            String string2 = "";
            if (list != null && list.size() > 0) {
                List<SeriesContentStruct> seriesContentTypes = seriesStructV2.seriesContentTypes;
                Intrinsics.checkNotNullExpressionValue(seriesContentTypes, "seriesContentTypes");
                Iterator<T> it = seriesContentTypes.iterator();
                while (it.hasNext()) {
                    String str3 = ((SeriesContentStruct) it.next()).name;
                    if (str3 == null) {
                        str3 = "";
                    }
                    arrayList.add(str3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str4 = (String) next;
                if (str4 != null && str4.length() != 0) {
                    arrayList2.add(next);
                }
            }
            textView2.setText(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "｜", null, null, 0, null, null, 62, null));
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS75S0200000_19.l1, R.id._3vc_res_0x7f0ac1bc);
            C817580VvV c817580VvV = (C817580VvV) aObjectS75S0200000_19.l0;
            View view = (View) aObjectS75S0200000_19.l1;
            c817580VvV.getClass();
            SeriesStatsStruct seriesStatsStruct = seriesStructV2.stats;
            if (seriesStatsStruct != null) {
                if (seriesStatsStruct.updatedToEpisode == seriesStatsStruct.totalEpisode) {
                    string2 = view.getContext().getString(R.string.__res_0x7f117ae3);
                    Intrinsics.checkNotNull(string2);
                } else {
                    String string3 = view.getContext().getString(R.string.__res_0x7f117ae4);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    string2 = String.format(string3, Arrays.copyOf(new Object[]{Long.valueOf(seriesStructV2.stats.updatedToEpisode), Long.valueOf(seriesStructV2.stats.totalEpisode)}, 2));
                    Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
                }
            }
            textView3.setText(string2);
            ((C817580VvV) aObjectS75S0200000_19.l0).LJIJJLI(challengeSafe);
            ((C817580VvV) aObjectS75S0200000_19.l0).l.setValue(Unit.INSTANCE);
        }
    }

    public AObjectS75S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
