package X;

import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.077i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18527077i {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC18532077n LIZ(Panel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (panel == Panel.BEAUTY) {
            return new C18528077j(null);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.isAnchor().getValue().booleanValue() && !roomContextLIZLLL.Fo1() && LiveFlavorUtils.isDouyin) {
            return new AbstractC18532077n() { // from class: X.077O
                public final List<C077V> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C077V[]{new C077V("互动能力", CollectionsKt__CollectionsKt.listOf((Object[]) new ToolbarButton[]{ToolbarButton.BGM, ToolbarButton.FNA_GROUP, ToolbarButton.FAN_GROUP_MANAGE, ToolbarButton.COMMENT, ToolbarButton.KTV_GROUP, ToolbarButton.VIDEO_PLAY, ToolbarButton.COMMERCE_MORE, ToolbarButton.GAME_PROMOTE_MORE, ToolbarButton.TRANSFORM_WIDGET_MORE, ToolbarButton.WELFARE_FOLD, ToolbarButton.POI, ToolbarButton.ACTIVITY_ZONE, ToolbarButton.ANCHOR_SHOW, ToolbarButton.GROUP_PURCHASE_MORE, ToolbarButton.LIVE_IM_ENTRANCE_MORE, ToolbarButton.ADVANCE_ANNOUNCEMENT, ToolbarButton.LINKMIC_SETTING, ToolbarButton.UNION_LIVE, ToolbarButton.OPEN_PLATFORM_MINI_APP_MORE, ToolbarButton.INTERACT_GIFT, ToolbarButton.LINKMIC_ANNOUNCE}), R.id._1jt_res_0x7f0ab349, R.id.j2o), new C077V("直播工具", CollectionsKt__CollectionsKt.listOf((Object[]) new ToolbarButton[]{ToolbarButton.PUSH_URL, ToolbarButton.BROADCAST_TASK, ToolbarButton.TASK_CENTER, ToolbarButton.PUBLIC_SCREEN_SELECTED_MESSAGE, ToolbarButton.PUBLIC_SCREEN_AI_HELPER, ToolbarButton.ANCHOR_CHAT_CHANNEL, ToolbarButton.PUBLIC_SCREEN_CONFIG, ToolbarButton.RECORD, ToolbarButton.ANCHOR_BACKTRACK, ToolbarButton.RECORD_COMBINE, ToolbarButton.SHARE, ToolbarButton.GUARD_BOX, ToolbarButton.BROADCAST_PAUSE, ToolbarButton.LIVE_MATRIX, ToolbarButton.DOU_PLUS_PROMOTE, ToolbarButton.REN_QI_BAO, ToolbarButton.BROADCAST_INFO, ToolbarButton.MESSAGE_PUSH, ToolbarButton.TICKET_SALE_ANCHOR_MORE, ToolbarButton.BROADCAST_RESTART, ToolbarButton.STABLE_MODE, ToolbarButton.LICENSE_INFO, ToolbarButton.FLOW_FEEDBACK, ToolbarButton.KEY_ROOM_INFO, ToolbarButton.PERMANENT_CHAT_ROOM, ToolbarButton.PERMANENT_CHAT_GUEST}), R.id._1jy_res_0x7f0ab34e, R.id.j2p), new C077V("基础功能", CollectionsKt__CollectionsKt.listOf((Object[]) new ToolbarButton[]{ToolbarButton.REVERSE_CAMERA, ToolbarButton.BROADCAST_GIFT, ToolbarButton.BROADCAST_ADMIN, ToolbarButton.MANAGE, ToolbarButton.QUESTION_AND_ANSWER}), R.id._1jj_res_0x7f0ab33f, R.id.j2n)});

                @Override // X.AbstractC18532077n
                public final String LIZIZ() {
                    return null;
                }

                @Override // X.AbstractC18532077n
                public final int LIZ(DataCenter dataCenter) {
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    if (C18523077e.LIZ.getValue().booleanValue()) {
                        return R.layout.__res_0x7f0d3a3e;
                    }
                    return R.layout.__res_0x7f0d3a3d;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC18532077n
                public final boolean LIZJ(List<ToolbarButton> buttons, ViewGroup rootView, Function2<? super ToolbarButton, ? super GridLayout, Unit> loader) {
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(buttons, "buttons");
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    Intrinsics.checkNotNullParameter(loader, "loader");
                    for (C077V c077v : this.LIZ) {
                        c077v.getClass();
                        List<ToolbarButton> list = c077v.LIZIZ;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (buttons.contains(obj)) {
                                arrayList.add(obj);
                            }
                        }
                        c077v.LJ = arrayList;
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, c077v.LIZJ);
                        if (textView != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, c077v.LIZLLL)) != null) {
                            boolean zIsEmpty = c077v.LJ.isEmpty();
                            boolean z = !zIsEmpty;
                            UtilityKotlinExtentionsKt.LJJIFFI(textView, z);
                            UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, z);
                            if (!zIsEmpty) {
                                textView.setText(c077v.LIZ);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                                Iterator<T> it = c077v.LJ.iterator();
                                while (it.hasNext()) {
                                    loader.invoke(it.next(), viewGroup);
                                }
                            }
                        }
                    }
                    return true;
                }
            };
        }
        return new C18526077h();
    }
}
