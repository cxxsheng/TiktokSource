package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2455409cz;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicStarWishMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicStarWishMessage extends BaseLiveMessage implements ILinkMicStarWishMessage, FlexModel.Delegated<ILinkMicStarWishMessage> {
    public static final C2455409cz Companion = new C2455409cz();
    public static final InterfaceC21248117ym<LinkMicStarWishMessage> META;
    public static final InterfaceC21252217zR meta_close_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_open_content;
    public static final InterfaceC21252217zR meta_update_content;

    @SerializedName("close_content")
    public LinkMicStarWishCloseContent _closeContent;

    @SerializedName("msg_type")
    public int _msgType;

    @SerializedName("open_content")
    public LinkMicStarWishOpenContent _openContent;

    @SerializedName("update_content")
    public LinkMicStarWishUpdateContent _updateContent;
    public final transient FlexModelDelegate<ILinkMicStarWishMessage> delegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishMessage
    public LinkMicStarWishCloseContent getCloseContent() {
        return this._closeContent;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishMessage
    public int getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishMessage
    public LinkMicStarWishOpenContent getOpenContent() {
        return this._openContent;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishMessage
    public LinkMicStarWishUpdateContent getUpdateContent() {
        return this._updateContent;
    }

    public final LinkMicStarWishCloseContent get_closeContent() {
        return this._closeContent;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public final LinkMicStarWishOpenContent get_openContent() {
        return this._openContent;
    }

    public final LinkMicStarWishUpdateContent get_updateContent() {
        return this._updateContent;
    }

    public void setCloseContent(LinkMicStarWishCloseContent linkMicStarWishCloseContent) {
        this._closeContent = linkMicStarWishCloseContent;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public void setOpenContent(LinkMicStarWishOpenContent linkMicStarWishOpenContent) {
        this._openContent = linkMicStarWishOpenContent;
    }

    public void setUpdateContent(LinkMicStarWishUpdateContent linkMicStarWishUpdateContent) {
        this._updateContent = linkMicStarWishUpdateContent;
    }

    public final void set_closeContent(LinkMicStarWishCloseContent linkMicStarWishCloseContent) {
        this._closeContent = linkMicStarWishCloseContent;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    public final void set_openContent(LinkMicStarWishOpenContent linkMicStarWishOpenContent) {
        this._openContent = linkMicStarWishOpenContent;
    }

    public final void set_updateContent(LinkMicStarWishUpdateContent linkMicStarWishUpdateContent) {
        this._updateContent = linkMicStarWishUpdateContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicStarWishMessage> getDelegate() {
        return this.delegate;
    }

    public LinkMicStarWishMessage() {
        this.type = MessageType.GUEST_STAR_WISH_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkMicStarWishMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_content", 100, new C21247617yh("webcast.im.LinkmicStarWishOpenContent"), AFLambdaS301S0000000_5.get$arr$(931));
        meta_open_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("close_content", 101, new C21247617yh("webcast.im.LinkmicStarWishCloseContent"), AFLambdaS301S0000000_5.get$arr$(929));
        meta_close_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("update_content", 102, new C21247617yh("webcast.im.LinkmicStarWishUpdateContent"), AFLambdaS301S0000000_5.get$arr$(932));
        meta_update_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(930));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicStarWishMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicStarWishMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicStarWishMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicStarWishMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicStarWishMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicStarWishMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GUEST_STAR_WISH_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkMicStarWishMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
