package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249311Cu6 extends SireCellNewStyleWithTextAndIcon implements C14U3 {

    /* renamed from: m, reason: collision with root package name */
    public HashMap<String, Room> f4672m;
    public ChatRoomLiveStateManager n;
    public ShareLiveStateController o;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
    public final int LJJII(RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        return R.drawable.im_share_live_cover;
    }

    @Override // X.C14U3
    public final String getShareTypeEcom() {
        return "";
    }

    @Override // X.C14U3
    public final boolean isPkCard() {
        return false;
    }

    @Override // X.C14U3
    public final void updateRoomLivePendant() {
    }

    @Override // X.C14U3
    public final void updateState() {
    }

    @Override // X.C14U3
    public final boolean useCache() {
        return true;
    }

    @Override // X.C14U3
    public final String getRoomOwnerId() {
        RefMsgHint refMsgHint = this.g;
        if (refMsgHint == null) {
            return null;
        }
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        if (!(refMsgContent instanceof ShareLiveContent)) {
            refMsgContent = null;
        }
        ShareLiveContent shareLiveContent = (ShareLiveContent) refMsgContent;
        if (shareLiveContent == null) {
            return null;
        }
        return shareLiveContent.getRoomOwnerId();
    }

    @Override // X.C14U3
    public final String getRoomSecOwnerId() {
        RefMsgHint refMsgHint = this.g;
        if (refMsgHint == null) {
            return null;
        }
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        if (!(refMsgContent instanceof ShareLiveContent)) {
            refMsgContent = null;
        }
        ShareLiveContent shareLiveContent = (ShareLiveContent) refMsgContent;
        if (shareLiveContent == null) {
            return null;
        }
        return shareLiveContent.getRoomSecOwnerId();
    }

    @Override // X.C14U3
    public final String getSecSender() {
        Message currentMsg;
        String secSender;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 == null || (currentMsg = interfaceC576170Mc0.getCurrentMsg()) == null || (secSender = currentMsg.getSecSender()) == null) {
            return "";
        }
        return secSender;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon, X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        View view;
        super.LJFF();
        ChatRoomLiveStateManager chatRoomLiveStateManager = (ChatRoomLiveStateManager) InjectionViewModelKt.LIZIZ(this.f, "live_state_manager");
        this.n = chatRoomLiveStateManager;
        if (chatRoomLiveStateManager != null) {
            chatRoomLiveStateManager.LJFF(this);
        }
        if (this.o == null && (view = this.d) != null) {
            this.o = new ShareLiveStateController(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZ() {
        /*
            r10 = this;
            java.lang.String r2 = r10.getRoomOwnerId()
            java.util.HashMap<java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r10.f4672m
            r3 = 0
            if (r0 == 0) goto Lc6
            java.lang.Object r1 = r0.get(r2)
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
        Lf:
            java.util.HashMap<java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r10.f4672m
            r9 = 1
            if (r0 == 0) goto Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r10.g
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r6 = r0.getRefMsgContent()
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent
            if (r0 != 0) goto L2a
            r6 = r3
        L2a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent r6 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent) r6
        L2c:
            if (r1 == 0) goto Lbb
            long r1 = r1.getId()
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto Lbb
            if (r6 == 0) goto Lc0
            java.lang.String r5 = r6.getRoomId()
        L3e:
            java.util.HashMap<java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room> r1 = r10.f4672m
            if (r1 == 0) goto L64
            java.lang.String r0 = r10.getRoomOwnerId()
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L64
            long r0 = r0.getId()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            long r1 = r4.longValue()
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L64
            java.lang.String r0 = r4.toString()
            if (r0 != 0) goto L66
        L64:
            java.lang.String r0 = ""
        L66:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lbb
            if (r6 == 0) goto Lbe
            java.util.List r1 = r6.getGroupIdList()
        L72:
            boolean r0 = X.C1748690vUu.LIZIZ(r1)
            if (r0 == 0) goto Lc9
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.0Mc0 r0 = r10.e
            if (r0 == 0) goto Lbc
            com.bytedance.im.core.model.Message r0 = r0.getCurrentMsg()
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.getConversationId()
        L89:
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lbb
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0Mc0 r0 = r10.e
            if (r0 == 0) goto La1
            com.bytedance.im.core.model.Message r0 = r0.getCurrentMsg()
            if (r0 == 0) goto La1
            java.lang.String r3 = r0.getConversationId()
        La1:
            com.bytedance.im.core.model.Conversation r2 = r1.LJII(r3)
            X.0xqJ r1 = X.C1838840xqJ.LIZIZ
            X.0y6W r0 = r1.LIZJ()
            boolean r0 = r0.LJIIJ(r2)
            if (r0 != 0) goto Lbb
            X.0y6W r0 = r1.LIZJ()
            int r0 = r0.LJI(r2)
            if (r0 == 0) goto Lc9
        Lbb:
            return r9
        Lbc:
            r0 = r3
            goto L89
        Lbe:
            r1 = r3
            goto L72
        Lc0:
            r5 = r3
            goto L3e
        Lc3:
            r6 = r3
            goto L2c
        Lc6:
            r1 = r3
            goto Lf
        Lc9:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249311Cu6.LJJIIZ():boolean");
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        ShareLiveContent shareLiveContent;
        boolean z;
        Room room;
        String str;
        String roomOwnerId;
        String roomOwnerId2;
        String schema;
        RefMsgHint refMsgHint = this.g;
        String roomSecOwnerId = null;
        if (refMsgHint != null) {
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            if (!(refMsgContent instanceof ShareLiveContent)) {
                refMsgContent = null;
            }
            shareLiveContent = (ShareLiveContent) refMsgContent;
        } else {
            shareLiveContent = null;
        }
        if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!NetworkUtils.LJ(AppContextManager.INSTANCE.getApplicationContext())) {
                DmtToast.makeNeutralToast(this.f, R.string.__res_0x7f116154).show();
                return;
            }
            if (!LJJIIZ()) {
                if (shareLiveContent != null && (schema = shareLiveContent.getSchema()) != null) {
                    String string = Uri.parse(schema).buildUpon().appendQueryParameter("enter_from_merge", "chat").appendQueryParameter("enter_method", "live_cover").appendQueryParameter("match_id", shareLiveContent.getMatchId()).appendQueryParameter("camera_id", shareLiveContent.getCameraId()).appendQueryParameter("camera_type", Integer.valueOf(shareLiveContent.getCameraType()).toString()).appendQueryParameter("share_platform", "chat_merge").appendQueryParameter("live_common_share_params", shareLiveContent.getLiveCommonShareParams()).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C16ET c16etLIZ = C1726060uuP.LIZ(string, "share_live_card");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                    return;
                }
                return;
            }
            C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://user/profile/", "share_live_card");
            c16etLIZ2.LJFF = "smart_router";
            if (shareLiveContent != null) {
                roomOwnerId2 = shareLiveContent.getRoomOwnerId();
            } else {
                roomOwnerId2 = null;
            }
            c16etLIZ2.LIZJ.putExtra("uid", roomOwnerId2);
            if (shareLiveContent != null) {
                roomSecOwnerId = shareLiveContent.getRoomSecOwnerId();
            }
            c16etLIZ2.LIZJ.putExtra("sec_user_id", roomSecOwnerId);
            c16etLIZ2.LIZJ.putExtra("enter_from", "chat");
            c16etLIZ2.LIZIZ();
            return;
        }
        if (LJJIIZ()) {
            C16ET c16etLIZ3 = C1726060uuP.LIZ("aweme://user/profile/", "share_live_card");
            c16etLIZ3.LJFF = "smart_router";
            if (shareLiveContent != null) {
                roomOwnerId = shareLiveContent.getRoomOwnerId();
            } else {
                roomOwnerId = null;
            }
            c16etLIZ3.LIZJ.putExtra("uid", roomOwnerId);
            if (shareLiveContent != null) {
                roomSecOwnerId = shareLiveContent.getRoomSecOwnerId();
            }
            c16etLIZ3.LIZJ.putExtra("sec_user_id", roomSecOwnerId);
            c16etLIZ3.LIZJ.putExtra("enter_from", "chat");
            c16etLIZ3.LIZIZ();
            return;
        }
        HashMap<String, Room> map = this.f4672m;
        if (map != null && map.containsKey(getRoomOwnerId())) {
            room = map.get(getRoomOwnerId());
        } else {
            room = null;
        }
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.n;
        if (chatRoomLiveStateManager != null) {
            chatRoomLiveStateManager.LJI(getRoomOwnerId());
        }
        ShareLiveStateController shareLiveStateController = this.o;
        if (shareLiveStateController != null) {
            ChatRoomLiveStateManager chatRoomLiveStateManager2 = this.n;
            if (chatRoomLiveStateManager2 != null) {
                str = chatRoomLiveStateManager2.b;
            } else {
                str = null;
            }
            shareLiveStateController.LIZJ(room, null, str, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
    public final UrlModel LJJIII(RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        BaseContent refMsgContent = refHint.getRefMsgContent();
        if (!(refMsgContent instanceof ShareLiveContent)) {
            refMsgContent = null;
        }
        ShareLiveContent shareLiveContent = (ShareLiveContent) refMsgContent;
        if (shareLiveContent == null) {
            return null;
        }
        return shareLiveContent.getRoomCover();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249311Cu6(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c59);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon, X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        super.LIZ(refMsgHint, c1702080uHj);
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        Message currentMsg = null;
        if (!(refMsgContent instanceof ShareLiveContent)) {
            refMsgContent = null;
        }
        ShareLiveContent shareLiveContent = (ShareLiveContent) refMsgContent;
        ShareLiveStateController shareLiveStateController = this.o;
        if (shareLiveStateController != null) {
            InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
            if (interfaceC576170Mc0 != null) {
                currentMsg = interfaceC576170Mc0.getCurrentMsg();
            }
            shareLiveStateController.b = currentMsg;
            shareLiveStateController.c = shareLiveContent;
        }
    }

    @Override // X.C14U3
    public final void setRoomData(HashMap<String, Room> map, HashMap<String, List<IChatGroupExtendData>> map2, HashMap<String, Long> roomUpdateTimeMap, Set<Long> set, HashMap<String, C2249371CuC> map3, HashMap<String, Boolean> map4) {
        Intrinsics.checkNotNullParameter(roomUpdateTimeMap, "roomUpdateTimeMap");
        this.f4672m = map;
    }
}
