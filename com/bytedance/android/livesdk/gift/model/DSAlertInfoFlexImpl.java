package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C17V4;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DSAlertInfoFlexImpl extends FlexModelBase<DSAlertInfo> implements DSAlertInfo, C07WH {
    public final String background;
    public final int errorCode;
    public final String icon;
    public final String leftButtonText;
    public final String limitScene;
    public final String rightButtonText;
    public final String schemaUrl;
    public final String slogan;
    public final String text;
    public final String title;

    public DSAlertInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DSAlertInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getBackground() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public int getErrorCode() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return ((Integer) dataNode.get(C17V4.LJIIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getIcon() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getLeftButtonText() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getLimitScene() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getRightButtonText() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getSchemaUrl() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getSlogan() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DSAlertInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        return (String) dataNode.get(C17V4.LJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSAlertInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        DSAlertInfo.Companion.getClass();
        dataNode.initWith(reader, C17V4.LJIIJJI);
    }
}
