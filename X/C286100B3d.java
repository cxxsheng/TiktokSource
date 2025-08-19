package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LivePadAdaptMultiWin;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286100B3d extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC285700B1p {
    public final Activity a;
    public final C285670B1m b;
    public final List<C0BBP> c;
    public String d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // X.InterfaceC285710B1q
    public final void LLJJJJJIL(int i) {
        if (i >= 0 && i < ((ArrayList) this.c).size()) {
            String groupId = ((C0BBP) ((ArrayList) this.c).get(i)).LIZ();
            Room roomLIZIZ = ((C0BBP) ((ArrayList) this.c).get(i)).LIZIZ();
            if (roomLIZIZ != null) {
                String keyword = this.d;
                String roomId = String.valueOf(roomLIZIZ.getId());
                String requestId = roomLIZIZ.getRequestId();
                if (requestId == null) {
                    requestId = "";
                }
                JsonObject logPb = ((C0BBP) ((ArrayList) this.c).get(i)).LIZLLL;
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(logPb, "logPb");
                HashMap map = new HashMap();
                map.put("log_pb", logPb.toString());
                map.put("impr_id", requestId);
                map.put("search_keyword", keyword);
                map.put("rank", String.valueOf(i));
                map.put("is_aladdin", "0");
                map.put("token_type", "live_ing");
                map.put("enter_from", "live_square");
                map.put("search_result_id", groupId);
                map.put("live_id", roomId);
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_result_click", false, map, LiveSearchLog.class);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) throws JSONException {
        String idStr;
        String str;
        Object obj;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < ((ArrayList) this.c).size()) {
            String groupId = ((C0BBP) ((ArrayList) this.c).get(adapterPosition)).LIZ();
            Room roomLIZIZ = ((C0BBP) ((ArrayList) this.c).get(adapterPosition)).LIZIZ();
            if (roomLIZIZ != null) {
                User owner = roomLIZIZ.getOwner();
                if (owner == null || (idStr = owner.getIdStr()) == null) {
                    idStr = "0";
                }
                HashMap map = new HashMap();
                map.put("enter_from_merge", "general_search");
                map.put("enter_method", "drawer_cover");
                map.put("anchor_id", idStr);
                map.put("room_id", String.valueOf(roomLIZIZ.getId()));
                String requestId = roomLIZIZ.getRequestId();
                String str3 = "";
                if (requestId == null) {
                    requestId = "";
                }
                map.put("request_id", requestId);
                map.put("action_type", "click");
                C285670B1m c285670B1m = this.b;
                if (c285670B1m == null || (str = c285670B1m.LJFF) == null) {
                    str = "live_merge";
                }
                map.put("previous_page", str);
                map.put("search_result_id", groupId);
                String requestId2 = roomLIZIZ.getRequestId();
                if (requestId2 == null) {
                    requestId2 = "";
                }
                map.put("search_id", requestId2);
                if (!roomLIZIZ.isReplay) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_live_recall", obj);
                map.put("live_type", C0C7G.LIZ(roomLIZIZ.getStreamType()));
                map.put("vr_type", String.valueOf(roomLIZIZ.getVRType()));
                map.putAll(C0C7G.LIZIZ(roomLIZIZ));
                if (roomLIZIZ.isMergeVSRoom()) {
                    LiveVSLog.p.getClass();
                    map.putAll(C930870aDq.LIZIZ(roomLIZIZ).LIZ());
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.a) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.a) != 6) {
                        str2 = "portrait";
                    } else {
                        str2 = "landscape";
                    }
                    map.put("vs_screen_type", str2);
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    String requestId3 = roomLIZIZ.getRequestId();
                    if (requestId3 == null) {
                        requestId3 = "";
                    }
                    jSONObject.put("search_id", requestId3);
                    jSONObject.put("search_result_id", groupId);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.ada.liv648", "ovatt1twi", "java/lang/Exception", ProfileManager.VERSION);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                map.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                int iLJ = ArgumentsBuilder.LJ(roomLIZIZ);
                if (iLJ != 14 && iLJ != 15) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_show", map, LiveSearchLog.class, C274780Aj3.class, C1777606qx.class);
                } else {
                    C18490075x.LIZJ.LIZJ("live_show", map, VSRoomLog.LJJIL.buildVSRoomLog(roomLIZIZ));
                }
                String keyword = this.d;
                String roomId = String.valueOf(roomLIZIZ.getId());
                String requestId4 = roomLIZIZ.getRequestId();
                if (requestId4 != null) {
                    str3 = requestId4;
                }
                JsonObject logPb = ((C0BBP) ((ArrayList) this.c).get(adapterPosition)).LIZLLL;
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(logPb, "logPb");
                HashMap map2 = new HashMap();
                map2.put("log_pb", logPb.toString());
                map2.put("impr_id", str3);
                map2.put("search_keyword", keyword);
                map2.put("enter_from", "live_square");
                map2.put("rank", String.valueOf(adapterPosition));
                map2.put("is_aladdin", "0");
                map2.put("token_type", "live_ing");
                map2.put("search_result_id", groupId);
                map2.put("live_id", roomId);
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_result_show", false, map2, LiveSearchLog.class);
            }
        }
    }

    public C286100B3d(FragmentActivity activity, C285670B1m c285670B1m) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = c285670B1m;
        this.c = new ArrayList();
        this.d = "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (i >= 0 && i < ((ArrayList) this.c).size()) {
            C0BBP c0bbp = (C0BBP) ((ArrayList) this.c).get(i);
            if (viewHolder instanceof C286070B3a) {
                C286070B3a c286070B3a = (C286070B3a) viewHolder;
                c286070B3a.bind(c0bbp.LIZIZ(), i);
                String groupId = c0bbp.LIZ();
                c286070B3a.getClass();
                Intrinsics.checkNotNullParameter(groupId, "groupId");
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC285690B1o interfaceC285690B1o;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C286070B3a.w;
        if (LivePadAdaptMultiWin.shouldAdapt()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4149, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4148, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C286070B3a c286070B3a = new C286070B3a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, parent);
        C285670B1m c285670B1m = this.b;
        c286070B3a.q = c285670B1m;
        c286070B3a.p = this;
        if (c285670B1m != null && (interfaceC285690B1o = c285670B1m.LIZ) != null && interfaceC285690B1o.LJIJJLI() > 0) {
            c286070B3a.r = (interfaceC285690B1o.LJIJJLI() / 2) - 9;
        }
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL()) {
            c286070B3a.f1377t.LIZ();
            c286070B3a.r = C1621630sBy.LIZJ(126.0f);
            c286070B3a.u = true;
        }
        return c286070B3a;
    }

    public final void LLLLIL(String searchKeyWord, List rooms) {
        String requestId;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(rooms);
        this.d = searchKeyWord;
        notifyDataSetChanged();
        C285670B1m c285670B1m = this.b;
        if (c285670B1m != null) {
            List<C0BBP> list = this.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Room roomLIZIZ = ((C0BBP) it.next()).LIZIZ();
                if (roomLIZIZ != null && (lValueOf = Long.valueOf(roomLIZIZ.getId())) != null) {
                    arrayList.add(lValueOf);
                }
            }
            c285670B1m.LIZIZ = CollectionsKt___CollectionsKt.toLongArray(arrayList);
        }
        C285670B1m c285670B1m2 = this.b;
        if (c285670B1m2 != null) {
            List<C0BBP> list2 = this.c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) list2).iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(ArgumentsBuilder.LJ(((C0BBP) it2.next()).LIZIZ())));
            }
            c285670B1m2.LIZJ = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
        }
        C285670B1m c285670B1m3 = this.b;
        if (c285670B1m3 != null) {
            List<C0BBP> list3 = this.c;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = ((ArrayList) list3).iterator();
            while (it3.hasNext()) {
                Room roomLIZIZ2 = ((C0BBP) it3.next()).LIZIZ();
                if (roomLIZIZ2 != null && (requestId = roomLIZIZ2.getRequestId()) != null) {
                    arrayList3.add(requestId);
                }
            }
            c285670B1m3.LIZLLL = (String[]) arrayList3.toArray(new String[0]);
        }
        C285670B1m c285670B1m4 = this.b;
        if (c285670B1m4 != null) {
            List<C0BBP> list4 = this.c;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator it4 = ((ArrayList) list4).iterator();
            while (it4.hasNext()) {
                arrayList4.add(((C0BBP) it4.next()).LIZ());
            }
            c285670B1m4.LJ = (String[]) arrayList4.toArray(new String[0]);
        }
    }
}
