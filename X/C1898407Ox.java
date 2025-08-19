package X;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.view.VSLinkedAvatarContainer;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1898407Ox extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final InterfaceC1898607Oz a;
    public final HSImageView b;
    public final TextView c;
    public final SimpleDraweeView d;
    public final TextView e;
    public VSLinkedRoomNode f;

    public final void h2(String clickPos) {
        String idString;
        String str;
        String idString2;
        Long lValueOf;
        String str2;
        EpisodeMod episodeMod;
        VSLinkedRoomNode vSLinkedRoomNode = this.f;
        if (vSLinkedRoomNode == null) {
            return;
        }
        DataCenter dataCenter = this.a.getDataCenter();
        Intrinsics.checkNotNullParameter(clickPos, "clickPos");
        HashMap map = new HashMap();
        map.put("tab_name", "relevant_live");
        map.put("vs_click_position", clickPos);
        Map<String, String> mapLIZ = C1883507Je.LIZ(dataCenter);
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        Long id = null;
        if (dataCenter != null) {
            if (vSLinkedRoomNode.isVS()) {
                Episode episodeExtra = vSLinkedRoomNode.getEpisodeExtra();
                if (episodeExtra != null && (episodeMod = episodeExtra.episodeMod) != null && episodeMod.episodeStage == 2) {
                    str = "vs_premiere";
                } else {
                    str = "vs_live";
                }
            } else {
                str = "normal_room";
            }
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("tab_name", "relevant_live");
            pairArr[1] = TuplesKt.to("to_room_type", str);
            pairArr[2] = TuplesKt.to("to_room_id", String.valueOf(vSLinkedRoomNode.getRoomId()));
            IBaseUser owner = vSLinkedRoomNode.getOwner();
            if (owner == null || (idString2 = owner.getIdString()) == null) {
                idString2 = "";
            }
            pairArr[3] = TuplesKt.to("to_anchor_id", idString2);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (vSLinkedRoomNode.isVS()) {
                Episode episodeExtra2 = vSLinkedRoomNode.getEpisodeExtra();
                if (episodeExtra2 != null) {
                    lValueOf = Long.valueOf(episodeExtra2.getId());
                } else {
                    lValueOf = null;
                }
                mapMutableMapOf.put("to_vs_episode_id", String.valueOf(lValueOf));
                Episode episodeExtra3 = vSLinkedRoomNode.getEpisodeExtra();
                if (episodeExtra3 != null) {
                    str2 = episodeExtra3.itemId;
                } else {
                    str2 = null;
                }
                mapMutableMapOf.put("to_vs_group_id", String.valueOf(str2));
            }
            mapMutableMapOf.putAll(map);
            AnonymousClass0701.LJIIJJI().sendLog("livesdk_relevant_live_panel_click", mapMutableMapOf, C274780Aj3.class, Room.class);
        }
        this.a.LJIIIZ().invoke();
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", "vs_player_detail");
        bundle.putString("enter_method", "vs_relevant_live_panel");
        IBaseUser owner2 = vSLinkedRoomNode.getOwner();
        if (owner2 != null) {
            idString = owner2.getIdString();
        } else {
            idString = null;
        }
        bundle.putString("anchor_id", idString);
        bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", this.a.LLJJ());
        IEpisodeExtraInfo episodeExtra4 = C1883907Ji.LJ(this.a.getDataCenter()).getEpisodeExtra();
        if (episodeExtra4 != null) {
            id = episodeExtra4.getId();
        }
        bundle.putString("live.intent.extra.VS_FROM_EPISODE_ID", String.valueOf(id));
        bundle.putLong("live.intent.extra.ROOM_ID", vSLinkedRoomNode.getRoomId());
        RxBus.LIZJ().LIZ(new C285720B1r(vSLinkedRoomNode.getRoomId(), bundle));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1898407Ox(View itemView, InterfaceC1898607Oz callback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        VSLinkedAvatarContainer vSLinkedAvatarContainer = (VSLinkedAvatarContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2r__res_0x7f0abaea);
        this.d = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbm);
        float f = 39;
        vSLinkedAvatarContainer.setCenterX(UtilityKotlinExtentionsKt.LJIIIZ(f));
        vSLinkedAvatarContainer.setCenterY(UtilityKotlinExtentionsKt.LJIIIZ(f));
        vSLinkedAvatarContainer.setRadius(UtilityKotlinExtentionsKt.LJIIIZ(9.0f));
        vSLinkedAvatarContainer.setEnableCircle(true);
        if (callback.getScene().enableLinkedGoWatchBtn()) {
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j3n);
        }
    }
}
