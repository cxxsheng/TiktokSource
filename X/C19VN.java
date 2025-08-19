package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullText;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19VN, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VN extends FragmentPagerAdapter {
    public final ArrayList<Fragment> a;
    public final ArrayList<C19VQ> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        Fragment fragment = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(fragment, "get(...)");
        return fragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.b.get(i).LIZIZ;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof Integer) {
            Iterator<C19VQ> it = this.b.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().LIZ != ((Number) obj).intValue()) {
                    i++;
                } else {
                    return i;
                }
            }
            return -1;
        }
        if (!(obj instanceof Fragment)) {
            return 0;
        }
        return this.a.indexOf(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19VN(C19VI c19vi, C19VF c19vf, FragmentManager fragmentManager) {
        String eventType;
        FragmentActivity activity;
        String aid;
        VideoItemParams videoItemParams;
        super(fragmentManager, 1);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ArrayList<Fragment> arrayList = new ArrayList<>();
        this.a = arrayList;
        ArrayList<C19VQ> arrayList2 = new ArrayList<>();
        this.b = arrayList2;
        if (c19vi != null && (videoItemParams = c19vi.b) != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "general_search")) {
            VideoAbstract videoAbstract = c19vi.n;
            if (videoAbstract != null) {
                String displayTitle = videoAbstract.getDisplayTitle();
                arrayList2.add(new C19VQ(0, displayTitle == null ? "视频摘要" : displayTitle));
                Aweme aweme = c19vi.getAweme();
                C0VEZ c0vez = new C0VEZ();
                Bundle bundle = new Bundle();
                bundle.putSerializable("aweme", aweme);
                c0vez.setArguments(bundle);
                arrayList.add(c0vez);
            }
            VideoFullText videoFullText = c19vi.f4514m;
            if (videoFullText != null) {
                String displayTitle2 = videoFullText.getDisplayTitle();
                arrayList2.add(new C19VQ(2, displayTitle2 == null ? "视频全文" : displayTitle2));
                Aweme aweme2 = c19vi.getAweme();
                C0VEY c0vey = new C0VEY();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("aweme", aweme2);
                c0vey.setArguments(bundle2);
                arrayList.add(c0vey);
            }
            Fragment fragment = c19vi.fragment;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                Aweme aweme3 = c19vi.getAweme();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("aweme_type", "video_total_text");
                eventMapBuilderNewBuilder.appendParam("action_type", "show");
                eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
                eventMapBuilderNewBuilder.appendParam("group_id", (aweme3 == null || (aid = aweme3.getAid()) == null) ? "" : aid);
                C1994307ko.b.getClass();
                eventMapBuilderNewBuilder.appendParam("search_id", C562730LvQ.LIZ(activity).getSearchId());
                eventMapBuilderNewBuilder.appendParam("search_result_id", C562730LvQ.LIZ(activity).getSearchResultId());
                eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "reportPanelShow", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
                return;
            }
            return;
        }
        arrayList2.add(new C19VQ(1, (String) VisualSpeechConfig.LJIILIIL.getValue()));
        C539480Kz1 c539480Kz1 = new C539480Kz1();
        c539480Kz1.c = c19vi;
        c539480Kz1.d = c19vf;
        arrayList.add(c539480Kz1);
    }
}
