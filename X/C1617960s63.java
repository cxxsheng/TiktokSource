package X;

import Y.ACListenerS7S0101000_2;
import Y.ATListenerS615S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.helper.LiveShareHelper;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MatchShareBackground;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617960s63 extends AbsPagerAdapter {
    public final FragmentActivity d;
    public final LiveVerticalViewPager e;
    public final Map<Integer, C1618030s6A> f;
    public final Map<Integer, Long> g;
    public MatchShareParam h;
    public int i;
    public boolean j;
    public boolean k;
    public final int l;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<CollectionItem> list = this.h.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LJJ(int i) {
        CollectionItem collectionItem;
        String collectionId;
        String collectionId2;
        if (this.h.getRoom() == null && this.h.g == null) {
            return;
        }
        HashMap map = new HashMap();
        List<CollectionItem> list = this.h.d;
        String collectionId3 = null;
        if (list != null) {
            collectionItem = list.get(i);
        } else {
            collectionItem = null;
        }
        MatchShareParam matchShareParam = this.h;
        String str = "";
        if (collectionItem == null || (collectionId = collectionItem.getCollectionId()) == null) {
            collectionId = "";
        }
        matchShareParam.c = collectionId;
        if (collectionItem != null) {
            collectionId3 = collectionItem.getCollectionId();
        }
        if (!TextUtils.isEmpty(collectionId3)) {
            if (collectionItem != null && (collectionId2 = collectionItem.getCollectionId()) != null) {
                str = collectionId2;
            }
            map.put("collection_id", str);
            map.put("multitab_select_tabid", "4");
        }
        LiveShareHelper.LIZIZ(this.d, this.h, collectionItem, map);
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Intrinsics.areEqual(p0, p1);
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, i, object);
        this.f.remove(Integer.valueOf(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1617960s63(FragmentActivity fragmentActivity, Context context, LiveVerticalViewPager viewPager) throws Resources.NotFoundException {
        int iLJIIL;
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.d = fragmentActivity;
        this.e = viewPager;
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new MatchShareParam("", "", "", new ArrayList(), new VideoViewParams(0, 0, 0, 0.0f), null, null, 0L, "", null, 0, new PublishParam("", "", 4, 0), "", new HashMap(), false, 0L);
        this.i = -1;
        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0s66
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1617960s63 c1617960s63 = this.a;
                if (i != c1617960s63.i) {
                    c1617960s63.i = i;
                    c1617960s63.h.k = i;
                    TimonTransmit.android_view_View_post(c1617960s63.e, new RunnableC1617970s64(c1617960s63, i));
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C1617960s63 c1617960s63 = this.a;
                if (!c1617960s63.j) {
                    c1617960s63.j = true;
                    if (i != c1617960s63.i) {
                        c1617960s63.i = i;
                        c1617960s63.h.k = i;
                        TimonTransmit.android_view_View_post(c1617960s63.e, new RunnableC1617970s64(c1617960s63, i));
                    }
                }
            }
        });
        if (C1621630sBy.LIZ(context)) {
            iLJIIL = C1621630sBy.LJIIL();
        } else {
            iLJIIL = 0;
        }
        this.l = iLJIIL;
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
    public final View getView(final int i, View view, ViewGroup viewGroup) throws Throwable {
        CollectionItem collectionItem;
        String title;
        EpisodeBasicInfo episodeBasicInfo;
        MatchShareBackground matchShareBackground;
        IImageModel verticalBackground;
        Room room;
        EpisodeExtraInfo episodeExtraInfo;
        MatchRoomInfo matchRoomInfo;
        MatchShareBackground matchShareBackground2;
        IImageModel verticalBackground2;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d4369, viewGroup, false);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1g9_res_0x7f0ab2e1);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1g8_res_0x7f0ab2e0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1g3_res_0x7f0ab2db);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1g7_res_0x7f0ab2df);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1g5_res_0x7f0ab2dd);
        List<CollectionItem> list = this.h.d;
        Integer numValueOf = null;
        if (list != null) {
            collectionItem = list.get(i);
            if (collectionItem != null) {
                numValueOf = Integer.valueOf(collectionItem.getCollectionType());
            }
        } else {
            collectionItem = null;
        }
        boolean z = true;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                textView2.setText("分享图片");
            } else if (numValueOf.intValue() == 2) {
                textView2.setText("分享视频");
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if ((this.h.getRoom() == null && this.h.g == null) || this.h.j != null) {
            z = false;
        }
        UtilityKotlinExtentionsKt.LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS615S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 2));
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = this.l + C1621630sBy.LIZJ(12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.07dm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    layoutParams2.height = (int) (C1621630sBy.LJIJ() * 0.5625f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    frameLayout.requestLayout();
                }
            });
        }
        if (collectionItem == null || ((title = collectionItem.getTitle()) == null && (title = collectionItem.getLocalPreviewTopTitle()) == null)) {
            title = "";
        }
        textView.setText(title);
        if (((LinkedHashMap) this.f).get(Integer.valueOf(i)) == null) {
            this.f.put(Integer.valueOf(i), new C1618030s6A(new InterfaceC1618050s6C() { // from class: X.0s65
                @Override // X.InterfaceC1618050s6C
                public final void LIZ() {
                    String collectionId;
                    CollectionItem collectionItem2;
                    List<CollectionItem> list2 = this.LIZ.h.d;
                    if (list2 == null || (collectionItem2 = (CollectionItem) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || (collectionId = collectionItem2.getCollectionId()) == null) {
                        collectionId = "";
                    }
                    C0BJ2.LIZJ(collectionId);
                }

                @Override // X.InterfaceC1618050s6C
                public final void onPlay() {
                    String collectionId;
                    String str;
                    CollectionItem collectionItem2;
                    List<CollectionItem> list2 = this.LIZ.h.d;
                    String str2 = "";
                    if (list2 == null || (collectionItem2 = (CollectionItem) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || (collectionId = collectionItem2.getCollectionId()) == null) {
                        collectionId = "";
                    }
                    MatchShareParam matchShareParam = this.LIZ.h;
                    if (matchShareParam != null && (str = matchShareParam.a) != null) {
                        str2 = str;
                    }
                    C0BJ2.LIZ(collectionId, str2);
                    this.LIZ.g.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
                }

                @Override // X.InterfaceC1618050s6C
                public final void onPause() {
                    String collectionId;
                    long jLongValue;
                    CollectionItem collectionItem2;
                    List<CollectionItem> list2 = this.LIZ.h.d;
                    if (list2 == null || (collectionItem2 = (CollectionItem) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || (collectionId = collectionItem2.getCollectionId()) == null) {
                        collectionId = "";
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long l = (Long) ((LinkedHashMap) this.LIZ.g).get(Integer.valueOf(i));
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C0BJ2.LIZIZ(jCurrentTimeMillis - jLongValue, collectionId);
                    this.LIZ.g.put(Integer.valueOf(i), 0L);
                }
            }));
        }
        C1618030s6A c1618030s6A = (C1618030s6A) ((LinkedHashMap) this.f).get(Integer.valueOf(i));
        if (c1618030s6A != null) {
            Intrinsics.checkNotNull(frameLayout);
            C1618060s6D.LIZIZ(false, frameLayout, c1618030s6A, C1621630sBy.LJIJ(), collectionItem);
        }
        if (this.h.getRoom() == null && this.h.g == null) {
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        IRoom room2 = this.h.getRoom();
        if ((room2 instanceof Room) && (room = (Room) room2) != null && (episodeExtraInfo = room.episodeExtra) != null && (matchRoomInfo = episodeExtraInfo.matchRoomInfo) != null && (matchShareBackground2 = matchRoomInfo.getMatchShareBackground()) != null && (verticalBackground2 = matchShareBackground2.getVerticalBackground()) != null) {
            ImageUtil.LJ(imageView, verticalBackground2, 0);
        }
        Episode episode = this.h.g;
        if (episode != null && (episodeBasicInfo = episode.episodeBasicInfo) != null && (matchShareBackground = episodeBasicInfo.getMatchShareBackground()) != null && (verticalBackground = matchShareBackground.getVerticalBackground()) != null) {
            ImageUtil.LJ(imageView, verticalBackground, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS7S0101000_2(i, this, 4));
        Intrinsics.checkNotNull(view);
        return view;
    }
}
