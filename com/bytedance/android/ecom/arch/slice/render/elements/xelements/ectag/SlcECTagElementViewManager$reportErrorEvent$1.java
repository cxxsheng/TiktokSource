package com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag;

import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes32.dex */
public final class SlcECTagElementViewManager$reportErrorEvent$1 extends Lambda implements Function0<HashMap<String, Object>> {
    public final /* synthetic */ String $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ String $tempDataType;
    public final /* synthetic */ String $tempTagShowPagePosition;
    public final /* synthetic */ String $tempTagShowScene;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlcECTagElementViewManager$reportErrorEvent$1(String str, String str2, String str3, String str4, String str5) {
        super(0);
        this.$errorCode = str;
        this.$errorMsg = str2;
        this.$tempTagShowScene = str3;
        this.$tempTagShowPagePosition = str4;
        this.$tempDataType = str5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("error_code", this.$errorCode);
        map.put("error_msg", this.$errorMsg);
        map.put("tag_show_scene", this.$tempTagShowScene);
        map.put("tag_show_page_position", this.$tempTagShowPagePosition);
        map.put("data_type", this.$tempDataType);
        map.put("component_type", "etag");
        SlcECTagElementViewManager.c5.getClass();
        SlcECTagElementViewManager.Companion.LIZ(map);
        return map;
    }
}
