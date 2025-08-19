package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0A59;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ListUserTag;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LinkmicAudienceRecommendItem implements InterfaceC2508409lX {
    public static final C0A59 Companion = new Object() { // from class: X.0A59
    };
    public static final InterfaceC21248117ym<LinkmicAudienceRecommendItem> META;
    public static final InterfaceC21252217zR meta_anchor;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_room_title;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("anchor")
    public IBaseUser _anchor;

    @SerializedName("linked_users")
    public List<? extends IAnchorLinkUserBridge> _linkedUser;

    @SerializedName("room_id")
    public Long _roomId;

    @SerializedName("room_title")
    public String _roomTitle;

    @SerializedName("tag")
    public ListUserTag _tag;

    @SerializedName("text")
    public String _text;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final IBaseUser getAnchor() {
        return this._anchor;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<IAnchorLinkUserBridge> getLinkedUser() {
        return this._linkedUser;
    }

    public final Long getRoomId() {
        return this._roomId;
    }

    public final String getRoomTitle() {
        return this._roomTitle;
    }

    public final ListUserTag getTag() {
        return this._tag;
    }

    public final String getText() {
        return this._text;
    }

    public final IBaseUser get_anchor() {
        return this._anchor;
    }

    public final List<IAnchorLinkUserBridge> get_linkedUser() {
        return this._linkedUser;
    }

    public final Long get_roomId() {
        return this._roomId;
    }

    public final String get_roomTitle() {
        return this._roomTitle;
    }

    public final ListUserTag get_tag() {
        return this._tag;
    }

    public final String get_text() {
        return this._text;
    }

    public final void setAnchor(IBaseUser iBaseUser) {
        this._anchor = iBaseUser;
    }

    public final void setLinkedUser(List<? extends IAnchorLinkUserBridge> list) {
        this._linkedUser = list;
    }

    public final void setRoomId(Long l) {
        this._roomId = l;
    }

    public final void setRoomTitle(String str) {
        this._roomTitle = str;
    }

    public final void setTag(ListUserTag listUserTag) {
        this._tag = listUserTag;
    }

    public final void setText(String str) {
        this._text = str;
    }

    public final void set_anchor(IBaseUser iBaseUser) {
        this._anchor = iBaseUser;
    }

    public final void set_linkedUser(List<? extends IAnchorLinkUserBridge> list) {
        this._linkedUser = list;
    }

    public final void set_roomId(Long l) {
        this._roomId = l;
    }

    public final void set_roomTitle(String str) {
        this._roomTitle = str;
    }

    public final void set_tag(ListUserTag listUserTag) {
        this._tag = listUserTag;
    }

    public final void set_text(String str) {
        this._text = str;
    }

    public LinkmicAudienceRecommendItem() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._roomId = 0L;
        this._linkedUser = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A59] */
    static {
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, C0A2Z.LIZJ, null);
        meta_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(825));
        meta_anchor = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        meta_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linked_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(826));
        meta_linked_users = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tag", 5, new C21247617yh("webcast.data.ListUserTag"), AFLambdaS301S0000000_5.get$arr$(827));
        meta_tag = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_title", 6, c260390A2g, null);
        meta_room_title = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicAudienceRecommendItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.linkmicAudienceRecommendItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(LinkmicAudienceRecommendItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicAudienceRecommendItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._roomId = 0L;
        this._linkedUser = CollectionsKt__CollectionsKt.emptyList();
        getDataNode().initWith(reader, META);
        if (this._linkedUser == null) {
            this._linkedUser = new ArrayList();
        }
    }
}
