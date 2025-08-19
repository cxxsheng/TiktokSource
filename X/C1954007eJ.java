package X;

import Y.ACListenerS0S1200000_2;
import Y.AComparatorS57S0000000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotListData;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotPanelInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonBubble;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1954007eJ implements InterfaceC18593079w {
    public static final C1954007eJ LIZ = new C1954007eJ();

    public static boolean LIZJ(CommonBubble commonBubble) {
        return !Intrinsics.areEqual(LivePluginProperties.LIVE_BROADCAST_BUBBLE_PLATFORM_HAS_SHOW.LIZ().get(String.valueOf(commonBubble.getId())), Boolean.TRUE);
    }

    public static void LIZLLL(String str, CommonBubble commonBubble) {
        String str2;
        String str3;
        RoomContext roomContextLIZLLL;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C04YG c04yg = RoomContext.R9;
        if (c04yg != null && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_anchor", str2);
        if (Intrinsics.areEqual(str, "create_page")) {
            str3 = "live_take_page";
        } else {
            str3 = "live_detail";
        }
        linkedHashMap.put("event_page", str3);
        linkedHashMap.put("text_detail", commonBubble.getText());
        String string = Long.valueOf(commonBubble.getId()).toString();
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("bubble_id", string);
        linkedHashMap.putAll(commonBubble.getExtra());
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_guide_bubble_click", linkedHashMap, Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC18593079w
    public final CompositeDisposable LIZIZ(Context context, String key, View itemView) {
        InterfaceC1702406ep<C0C5F> interfaceC1702406epBm1;
        C0C5F value;
        BubbleDotListData bubbleDotListData;
        Map<String, BubbleDotPanelInfo> listData;
        BubbleDotPanelInfo bubbleDotPanelInfo;
        Map<String, ItemBubbleInfo> itemBubbles;
        ItemBubbleInfo itemBubbleInfo;
        List<CommonBubble> bubble;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(key, "key");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epBm1 = roomContextLIZLLL.Bm1()) != null && (value = interfaceC1702406epBm1.getValue()) != null && (bubbleDotListData = value.LJI) != null && (listData = bubbleDotListData.getListData()) != null && (bubbleDotPanelInfo = listData.get("room_toolbar_anchor")) != null && (itemBubbles = bubbleDotPanelInfo.getItemBubbles()) != null && (itemBubbleInfo = itemBubbles.get(key)) != null && (bubble = itemBubbleInfo.getBubble()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : bubble) {
                if (LIZJ((CommonBubble) obj)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS57S0000000_3(0));
            if (listSortedWith != null && !listSortedWith.isEmpty()) {
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    Disposable disposableLJ = LJ(context, itemView, (CommonBubble) it.next(), "room_toolbar_anchor", BubblePosition.Top);
                    if (disposableLJ != null) {
                        compositeDisposable.add(disposableLJ);
                    }
                }
                return compositeDisposable;
            }
        }
        return null;
    }

    public static Disposable LJ(final Context context, final View itemView, final CommonBubble bubbleInfo, final String showPath, final BubblePosition position) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(bubbleInfo, "bubbleInfo");
        Intrinsics.checkNotNullParameter(showPath, "showPath");
        Intrinsics.checkNotNullParameter(position, "position");
        if (!LIZJ(bubbleInfo)) {
            return null;
        }
        return ((InterfaceC1419010mvA) Single.timer(bubbleInfo.getDuration(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) context))).LIZ(new Consumer() { // from class: X.07eK
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i;
                int i2;
                String str;
                String str2;
                RoomContext roomContextLIZLLL;
                InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                Context context2 = context;
                View view = itemView;
                CommonBubble commonBubble = bubbleInfo;
                String str3 = showPath;
                BubblePosition bubblePosition = position;
                View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d3848, (ViewGroup) null);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub9);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubv);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uby);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubz);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubx);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubw);
                HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub__res_0x7f0a85b5);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uca);
                imageView.setVisibility(8);
                if (textView != null) {
                    textView.setText(commonBubble.getText());
                }
                if (commonBubble.getIcon().length() == 0) {
                    hSImageView.setVisibility(8);
                } else {
                    hSImageView.setVisibility(0);
                    ImageLoader.LJIIJ(hSImageView, commonBubble.getIcon());
                }
                if (commonBubble.getSchema().length() > 0) {
                    imageView.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS0S1200000_2(context2, commonBubble, str3, 3));
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                int i3 = 4;
                if (iArr[0] + (view.getWidth() / 2) < ScreenUtils.getPortraitWidth() / 3) {
                    if (bubblePosition == BubblePosition.Bottom) {
                        i = 0;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
                        }
                    } else {
                        i = 0;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                        }
                    }
                    i3 = 3;
                } else if (iArr[0] + (view.getWidth() / 2) > (ScreenUtils.getPortraitWidth() * 2) / 3) {
                    if (bubblePosition == BubblePosition.Bottom) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
                        }
                        i = 0;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                        }
                    } else {
                        i = 0;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                    }
                } else {
                    i = 0;
                    if (bubblePosition == BubblePosition.Bottom) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
                        }
                    } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                    }
                    i3 = 0;
                }
                C1438100nPx c1438100nPx = new C1438100nPx(context2);
                c1438100nPx.d = viewInflate;
                c1438100nPx.e = i;
                c1438100nPx.f6901m = 5L;
                c1438100nPx.n = true;
                c1438100nPx.l = true;
                c1438100nPx.x = new InterfaceC1438110nPy() { // from class: X.07eL
                    @Override // X.InterfaceC1438110nPy
                    public final void LIZ(C1438100nPx c1438100nPx2, View view2) {
                    }
                };
                c1438100nPx.LIZ();
                if (bubblePosition == BubblePosition.Bottom) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                c1438100nPx.LJIIIIZZ(view, i2, i3, 0, 0);
                PluginProperty<HashMap<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_BUBBLE_PLATFORM_HAS_SHOW;
                HashMap<String, Boolean> mapLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(String.valueOf(commonBubble.getId()), Boolean.TRUE);
                C289910BHu.LJ(pluginProperty, mapLIZ);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C04YG c04yg = RoomContext.R9;
                if (c04yg != null && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_anchor", str);
                if (Intrinsics.areEqual(str3, "create_page")) {
                    str2 = "live_take_page";
                } else {
                    str2 = "live_detail";
                }
                linkedHashMap.put("event_page", str2);
                linkedHashMap.put("text_detail", commonBubble.getText());
                String string = Long.valueOf(commonBubble.getId()).toString();
                if (string == null) {
                    string = "";
                }
                linkedHashMap.put("bubble_id", string);
                linkedHashMap.putAll(commonBubble.getExtra());
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_guide_bubble_show", linkedHashMap, Room.class, C274780Aj3.class);
            }
        });
    }

    @Override // X.InterfaceC18593079w
    public final CompositeDisposable LIZ(Context context, View itemView, ItemBubbleInfo itemBubbleInfo, String showPath, BubblePosition position) {
        List<CommonBubble> bubble;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(showPath, "showPath");
        Intrinsics.checkNotNullParameter(position, "position");
        if (context != null && itemBubbleInfo != null && (bubble = itemBubbleInfo.getBubble()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : bubble) {
                if (LIZJ((CommonBubble) obj)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS57S0000000_3(1));
            if (listSortedWith != null && !listSortedWith.isEmpty()) {
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    Disposable disposableLJ = LJ(context, itemView, (CommonBubble) it.next(), showPath, position);
                    if (disposableLJ != null) {
                        compositeDisposable.add(disposableLJ);
                    }
                }
                return compositeDisposable;
            }
        }
        return null;
    }
}
