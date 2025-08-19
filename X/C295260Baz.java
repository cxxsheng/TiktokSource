package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Baz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295260Baz extends C0XF0<LinkPlayerInfo, C295300Bb3> {
    public final InterfaceC295410BbE b;
    public final int c;

    public C295260Baz(InterfaceC295410BbE callback, int i) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
        this.c = i;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cbf, parent, false);
        List<InterfaceC295390BbC> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295390BbC[]{C295320Bb5.LIZ, C295330Bb6.LIZ, C295350Bb8.LIZ, C295790Bbq.LIZ, C295210Bau.LIZ});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (InterfaceC295390BbC interfaceC295390BbC : listListOf) {
            AbstractC295400BbD abstractC295400BbDLIZIZ = interfaceC295390BbC.LIZIZ();
            Context context = inflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair pair = new Pair(abstractC295400BbDLIZIZ, interfaceC295390BbC.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C295300Bb3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b, linkedHashMap);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, LinkPlayerInfo linkPlayerInfo) {
        int i;
        User user;
        String strRelease;
        SpannableString spannableString;
        int i2;
        int i3;
        int i4;
        String str;
        Object obj;
        String str2;
        String str3;
        String strValueOf;
        String string;
        MicPosTagInfo micPosTagInfo;
        String idString;
        boolean zIsSubscriber;
        C295300Bb3 holder = (C295300Bb3) viewHolder;
        LinkPlayerInfo item = linkPlayerInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.c == 1 && item.listUserType == 1 && !item.mHasExposed) {
            IBaseUser user2 = item.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            long j = KtExtFunsKt.parseLong(idString);
            boolean z = item.isActive;
            boolean z2 = item.isHasInvited;
            IBaseUser user3 = item.getUser();
            if (user3 != null) {
                zIsSubscriber = user3.isSubscriber();
            } else {
                zIsSubscriber = false;
            }
            C294060BXt.LIZJ(j, false, z, z2, zIsSubscriber);
            item.mHasExposed = true;
        }
        holder.getClass();
        InterfaceC295410BbE interfaceC295410BbE = holder.b;
        if (interfaceC295410BbE != null) {
            interfaceC295410BbE.isGame();
        }
        if (holder.v) {
            holder.itemView.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e26));
        }
        UtilityKotlinExtentionsKt.LJIJI(holder.e);
        IBaseUser user4 = item.getUser();
        if (user4 != null && (user = (User) ModelXCastToKt.toModel(user4)) != null) {
            holder.g.setText(user.getNickName());
            ImageUtil.LJIIL(holder.f, user.getAvatarThumb());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.f, C05F3.LIZ(500L, new ALambdaS229S0300000_6(holder, item, user, 9)));
            if (TextUtils.isEmpty(item.location) && holder.a == 1) {
                holder.o.setVisibility(8);
            } else {
                holder.o.setVisibility(0);
            }
            if (holder.a == 1) {
                UtilityKotlinExtentionsKt.LJIJI(holder.p);
            }
            if (user.getGender() == 1) {
                holder.k.setVisibility(0);
                holder.k.setImageResource(R.drawable.__res_0x7f086828);
            } else if (user.getGender() == 2) {
                holder.k.setVisibility(0);
                holder.k.setImageResource(R.drawable.__res_0x7f086827);
            } else {
                holder.k.setVisibility(8);
            }
            LinearLayout linearLayout = holder.h;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, 1, linearLayout.getChildCount() - 1);
            InterfaceC295390BbC[] interfaceC295390BbCArr = new InterfaceC295390BbC[5];
            C295320Bb5 c295320Bb5 = C295320Bb5.LIZ;
            C295320Bb5.LIZJ = new WeakReference<>(user);
            if (!c295320Bb5.LIZLLL()) {
                c295320Bb5 = null;
            }
            interfaceC295390BbCArr[0] = c295320Bb5;
            C295350Bb8 c295350Bb8 = C295350Bb8.LIZ;
            C295350Bb8.LIZJ = new WeakReference<>(user);
            if (!c295350Bb8.LIZLLL()) {
                c295350Bb8 = null;
            }
            interfaceC295390BbCArr[1] = c295350Bb8;
            C295330Bb6 c295330Bb6 = C295330Bb6.LIZ;
            C295330Bb6.LIZIZ = new WeakReference<>(user);
            if (!c295330Bb6.LIZLLL()) {
                c295330Bb6 = null;
            }
            interfaceC295390BbCArr[2] = c295330Bb6;
            C295210Bau c295210Bau = C295210Bau.LIZ;
            WeakReference<LinkPlayerInfo> weakReference = new WeakReference<>(item);
            C295210Bau.LIZJ = weakReference;
            LinkPlayerInfo linkPlayerInfo2 = weakReference.get();
            if (linkPlayerInfo2 == null || (micPosTagInfo = linkPlayerInfo2.micPosTagInfo) == null || micPosTagInfo.getTagType() <= 0 || !QrCodeConfigHelper.LIZIZ(micPosTagInfo.getPositionTagName())) {
                c295210Bau = null;
            }
            interfaceC295390BbCArr[3] = c295210Bau;
            C295790Bbq c295790Bbq = C295790Bbq.LIZ;
            C295790Bbq.LIZJ = new WeakReference<>(C295790Bbq.LIZLLL(user));
            if (!c295790Bbq.LJ()) {
                c295790Bbq = null;
            }
            interfaceC295390BbCArr[4] = c295790Bbq;
            for (InterfaceC295390BbC interfaceC295390BbC : C295450BbI.LIZLLL(CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt__CollectionsKt.mutableListOf(interfaceC295390BbCArr)), ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentOpen())) {
                View view = holder.c.get(interfaceC295390BbC.LIZIZ());
                if (view != null) {
                    if (interfaceC295390BbC instanceof C295350Bb8) {
                        UserHonor userHonor = user.getUserHonor();
                        if (userHonor == null || (string = Integer.valueOf(userHonor.getLevel()).toString()) == null) {
                            string = "null";
                        }
                        holder.q = string;
                    }
                    interfaceC295390BbC.LIZJ(view);
                    holder.h.addView(view);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.j, C05F3.LIZ(500L, new ALambdaS479S0200000_6(holder, item, 55)));
            String str4 = "";
            if (!HostEnv.LIZIZ() && !HostEnv.LIZJ()) {
                holder.i.setText(TimeUtils.getTimeDescription(C1621630sBy.LJI(), 1000 * item.getModifyTime()));
            } else {
                TextView textView = holder.i;
                long j2 = 1000;
                String timeDescription = TimeUtils.getTimeDescription(C1621630sBy.LJI(), item.getModifyTime() * j2, C0C58.LJIIL().LJJJIL * j2);
                if (item.listUserFromType != 4) {
                    spannableString = new SpannableString(timeDescription);
                } else {
                    IBaseUser invitor = item.getInvitor();
                    if (invitor == null || (strRelease = invitor.getNickName()) == null) {
                        strRelease = "";
                    }
                    if (strRelease.length() > 8) {
                        StringBuilder sb = StringBuilderCache.get();
                        String strSubstring = strRelease.substring(0, 8);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        sb.append("...");
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("被 ");
                    sb2.append(strRelease);
                    sb2.append(" 邀请");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(timeDescription);
                    sb3.append(strRelease2);
                    spannableString = new SpannableString(StringBuilderCache.release(sb3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), timeDescription.length() + 2, timeDescription.length() + 2 + strRelease.length(), 18);
                }
                textView.setText(spannableString);
            }
            holder.l.setText(item.location);
            if (TextUtils.isEmpty(item.location)) {
                holder.l.setVisibility(8);
                holder.f1416m.setVisibility(8);
                holder.n.setVisibility(8);
                i2 = 0;
            } else {
                i2 = 0;
                holder.l.setVisibility(0);
                holder.f1416m.setVisibility(0);
                if (holder.a == 0) {
                    holder.n.setVisibility(0);
                } else {
                    holder.n.setVisibility(8);
                }
            }
            if (holder.a == 0) {
                holder.i.setVisibility(i2);
                TextView textView2 = holder.p;
                PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIL;
                if (pluginProperty.LIZ().booleanValue()) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                textView2.setVisibility(i3);
                TextView textView3 = holder.p;
                if (textView3 != null && textView3.getVisibility() == 0) {
                    TextView textView4 = holder.p;
                    if (holder.getAdapterPosition() < holder.d) {
                        strValueOf = String.valueOf(holder.getAdapterPosition());
                    } else {
                        strValueOf = "99+";
                    }
                    textView4.setText(strValueOf);
                }
                TextView textView5 = holder.j;
                if (!pluginProperty.LIZ().booleanValue() && item.applyTypeNew != LinkApplyType.PREPARE_APPLY.getValue()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                textView5.setVisibility(i4);
                if (item.isHasApplied) {
                    holder.j.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a1b7));
                    holder.j.setBackgroundResource(R.drawable.__res_0x7f086312);
                } else {
                    holder.j.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a1b2));
                    holder.j.setBackgroundResource(R.drawable.__res_0x7f08633b);
                    String idStr = user.getIdStr();
                    WaitingListUserInfo waitingListUserInfo = item.waitingListUserInfo;
                    if (waitingListUserInfo != null) {
                        str = waitingListUserInfo.applyReason;
                    } else {
                        str = null;
                    }
                    boolean z3 = holder.v;
                    String fanTicket = String.valueOf(item.getFanTicket());
                    String relationship = item.getRelationship();
                    Intrinsics.checkNotNullExpressionValue(relationship, "getRelationship(...)");
                    String topR = item.getTopR();
                    Intrinsics.checkNotNullExpressionValue(topR, "getTopR(...)");
                    String userLevel = holder.q;
                    Long lValueOf = Long.valueOf(item.getLinkMicPosTagType());
                    Intrinsics.checkNotNullParameter(fanTicket, "fanTicket");
                    Intrinsics.checkNotNullParameter(userLevel, "userLevel");
                    HashMap map = new HashMap();
                    map.put("live_type", "video_live");
                    if (idStr == null) {
                        idStr = "";
                    }
                    map.put("applicant_id", idStr);
                    if (1 == 0) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map.put("is_application_valid", obj);
                    if (z3) {
                        str2 = "anchor";
                    } else {
                        str2 = "administrator";
                    }
                    map.put("pass_type", str2);
                    if (TextUtils.isEmpty(str)) {
                        map.put("is_application", "0");
                    } else {
                        map.put("is_application", ProfileManager.VERSION);
                        if (str != null) {
                            str4 = str;
                        }
                        map.put("application_message", str4);
                    }
                    map.put("request_page", "list");
                    if (z3 || C267220ASn.LIZLLL()) {
                        Integer numLIZ = C0C07.LLJJJJJIL.LIZ();
                        if (numLIZ != null && numLIZ.intValue() == 41) {
                            str3 = "money_first";
                        } else {
                            str3 = "time_first";
                        }
                        map.put("ordering_mode", str3);
                        map.put("money", fanTicket);
                        map.put("relationship", relationship);
                        map.put("top_r", topR);
                        map.put("contribution_level", userLevel);
                    }
                    if (lValueOf != null) {
                        lValueOf.longValue();
                        map.put("tag_type", String.valueOf(lValueOf));
                    }
                    C312600C7b.LIZ(map);
                    C312600C7b.LIZJ(map);
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_pass_show", map, Room.class, C274780Aj3.class);
                }
            } else {
                holder.i.setVisibility(8);
                if (item.isHasInvited) {
                    holder.j.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a225));
                    holder.j.setBackgroundResource(R.drawable.__res_0x7f086312);
                } else {
                    holder.j.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a221));
                    holder.j.setBackgroundResource(R.drawable.__res_0x7f08633b);
                }
            }
            item.mHasExposed = true;
        }
        List<KtvMusic> list = item.songList;
        if (list != null && !list.isEmpty()) {
            holder.o.setVisibility(8);
            holder.r.setVisibility(0);
            long j3 = item.orderedSongCount;
            if (((int) j3) == 1) {
                holder.u.setVisibility(8);
                i = 0;
            } else {
                i = 0;
                holder.u.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a2c0, Long.valueOf(j3)));
                holder.u.setVisibility(0);
            }
            holder.s.setText(list.get(i).LJIJJ());
            if (item.listUserFromType == 2) {
                holder.f1417t.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c8c));
            }
        }
    }
}
