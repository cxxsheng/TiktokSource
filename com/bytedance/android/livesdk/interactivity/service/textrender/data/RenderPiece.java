package com.bytedance.android.livesdk.interactivity.service.textrender.data;

import X.C1596570rXY;
import X.InterfaceC1581150r8g;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceGift;
import com.bytedance.android.live.base.model.message.ITextPieceHeart;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPiecePatternRef;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.live.base.model.user.PublicAreaBadge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class RenderPiece implements ITextPiece {
    public static final C1596570rXY Companion = new Object() { // from class: X.0rXY
    };
    public PublicAreaBadge badge;
    public List<RenderPiece> bindUserBadgePieceList;
    public InterfaceC1581150r8g clickAction;
    public SchemaInfo convertedSchema;
    public Integer imageDefaultRes;
    public boolean isBadgePiece;
    public String text;
    public int textIndex;
    public ITextPiece tp;
    public int verticalOffset;

    public final PublicAreaBadge getBadge() {
        return this.badge;
    }

    public final List<RenderPiece> getBindUserBadgePieceList() {
        return this.bindUserBadgePieceList;
    }

    public final InterfaceC1581150r8g getClickAction() {
        return this.clickAction;
    }

    public final SchemaInfo getConvertedSchema() {
        return this.convertedSchema;
    }

    public final Integer getImageDefaultRes() {
        return this.imageDefaultRes;
    }

    public final int getTextIndex() {
        return this.textIndex;
    }

    public final ITextPiece getTp() {
        return this.tp;
    }

    public final int getVerticalOffset() {
        return this.verticalOffset;
    }

    public final boolean isBadgePiece() {
        return this.isBadgePiece;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public ITextFormat getFormat() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getFormat();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public ITextPieceGift getGiftValue() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getGiftValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public ITextPieceHeart getHeartValue() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getHeartValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public ITextPieceImage getImageValue() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getImageValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public ITextPiecePatternRef getPatternRefValue() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getPatternRefValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public String getRefKey() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getRefKey();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public String getSchemaKey() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getSchemaKey();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public String getStringValue() {
        String stringValue;
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece == null || (stringValue = iTextPiece.getStringValue()) == null) {
            return "";
        }
        return stringValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public int getType() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getType();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public ITextPieceUser getUserValue() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.getUserValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public boolean isNormalPiece() {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            return iTextPiece.isNormalPiece();
        }
        return false;
    }

    public final String getText() {
        if (getType() == PieceType.IMAGE.getPieceType() && StringsKt__StringsKt.isBlank(this.text)) {
            return "* ";
        }
        return this.text;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderPiece(textIndex=");
        sb.append(this.textIndex);
        sb.append(", text='");
        sb.append(getText());
        sb.append("', super = ");
        sb.append(super.toString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBadge(PublicAreaBadge publicAreaBadge) {
        this.badge = publicAreaBadge;
    }

    public final void setBadgePiece(boolean z) {
        this.isBadgePiece = z;
    }

    public final void setBindUserBadgePieceList(List<RenderPiece> list) {
        this.bindUserBadgePieceList = list;
    }

    public final RenderPiece setClickAction(InterfaceC1581150r8g interfaceC1581150r8g) {
        this.clickAction = interfaceC1581150r8g;
        return this;
    }

    public final void setConvertedSchema(SchemaInfo schemaInfo) {
        this.convertedSchema = schemaInfo;
    }

    public final void setImageDefaultRes(Integer num) {
        this.imageDefaultRes = num;
    }

    public final void setTextIndex(int i) {
        this.textIndex = i;
    }

    public final void setTp(ITextPiece iTextPiece) {
        this.tp = iTextPiece;
    }

    public final void setVerticalOffset(int i) {
        this.verticalOffset = i;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setFormat(ITextFormat iTextFormat) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setFormat(iTextFormat);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setGiftValue(ITextPieceGift iTextPieceGift) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setGiftValue(iTextPieceGift);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setHeartValue(ITextPieceHeart iTextPieceHeart) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setHeartValue(iTextPieceHeart);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setImageValue(ITextPieceImage iTextPieceImage) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setImageValue(iTextPieceImage);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setNormalPiece(boolean z) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setNormalPiece(z);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setPatternRefValue(ITextPiecePatternRef iTextPiecePatternRef) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setPatternRefValue(iTextPiecePatternRef);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setRefKey(String str) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setRefKey(str);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setSchemaKey(String str) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setSchemaKey(str);
        }
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setType(int i) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setType(i);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setUserValue(ITextPieceUser iTextPieceUser) {
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setUserValue(iTextPieceUser);
        }
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITextPiece>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new UnsupportedOperationException();
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITextPiece>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new UnsupportedOperationException();
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setStringValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ITextPiece iTextPiece = this.tp;
        if (iTextPiece != null) {
            iTextPiece.setStringValue(value);
        }
    }

    public RenderPiece(ITextPiece iTextPiece) {
        this.textIndex = -1;
        this.text = "  ";
        this.tp = iTextPiece;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RenderPiece(ITextPiece iTextPiece, String text) {
        this(iTextPiece);
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }
}
