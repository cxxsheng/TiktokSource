package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.DoubleParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.PercentParam;
import com.bytedance.ies.bullet.service.sdk.param.PopupTriggerType;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540060q4P extends C1540050q4O {
    public BooleanParam LJIIIIZZ;
    public DoubleParam LJIIIZ;
    public BooleanParam LJIIJ;
    public BooleanParam LJIIJJI;
    public BooleanParam LJIIL;
    public BooleanParam LJIILIIL;
    public BooleanParam LJIILJJIL;
    public BooleanParam LJIILL;
    public DoubleParam LJIILLIIL;
    public DoubleParam LJIIZILJ;
    public BooleanParam LJIJ;
    public BooleanParam LJIJI;
    public DoubleParam LJIJJ;
    public PercentParam LJIJJLI;
    public DoubleParam LJIL;
    public PercentParam LJJ;
    public BooleanParam LJJI;
    public BooleanParam LJJIFFI;
    public BooleanParam LJJII;
    public BooleanParam LJJIII;
    public BooleanParam LJJIIJ;
    public UIColorParam LJJIIJZLJL;
    public UIColorParam LJJIIZ;
    public StringParam LJJIIZI;
    public IntegerParam LJJIJ;
    public C1540080q4R LJJIJIIJI;
    public DoubleParam LJJIJIIJIL;
    public StringParam LJJIJIL;
    public UIColorParam LJJIJL;
    public IntegerParam LJJIJLIJ;
    public C1540070q4Q LJJIL;
    public C1540080q4R LJJIZ;
    public BooleanParam LJJJ;
    public PercentParam LJJJI;
    public BooleanParam LJJJIL;
    public DoubleParam LJJJJ;
    public PercentParam LJJJJI;
    public BooleanParam LJJJJIZL;
    public BooleanParam LJJJJJ;
    public BooleanParam LJJJJJL;
    public BooleanParam LJJJJL;

    /* JADX WARN: Type inference failed for: r1v30, types: [X.0q4Q] */
    @Override // X.C1540050q4O, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(final ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.TRUE;
        this.LJIIIIZZ = new BooleanParam(schemaData, "allowClosed", bool);
        this.LJIIIZ = new DoubleParam(schemaData, "aspect_ratio", null);
        Boolean bool2 = Boolean.FALSE;
        this.LJIIJ = new BooleanParam(schemaData, "click_through_mask", bool2);
        this.LJIIJJI = new BooleanParam(schemaData, "close_by_gesture", null);
        this.LJIIL = new BooleanParam(schemaData, "close_by_mask", null);
        this.LJIILIIL = new BooleanParam(schemaData, "disable_immersive", null);
        this.LJIILJJIL = new BooleanParam(schemaData, "drag_back", null);
        this.LJIILL = new BooleanParam(schemaData, "drag_by_gesture", null);
        Double dValueOf = Double.valueOf(0.0d);
        this.LJIILLIIL = new DoubleParam(schemaData, "drag_down_close_threshold", dValueOf);
        this.LJIIZILJ = new DoubleParam(schemaData, "drag_down_threshold", dValueOf);
        this.LJIJ = new BooleanParam(schemaData, "drag_except_statusbar", null);
        this.LJIJI = new BooleanParam(schemaData, "drag_follow_gesture", bool);
        this.LJIJJ = new DoubleParam(schemaData, "drag_height", null);
        this.LJIJJLI = new PercentParam(schemaData, "drag_height_percent", null);
        this.LJIL = new DoubleParam(schemaData, "drag_up_threshold", dValueOf);
        this.LJJ = new PercentParam(schemaData, "height_percent", null);
        this.LJJI = new BooleanParam(schemaData, "hide_nav_bar", bool);
        this.LJJIFFI = new BooleanParam(schemaData, "is_adjust_pan", bool);
        this.LJJII = new BooleanParam(schemaData, "keyboard_adjust", bool2);
        this.LJJIII = new BooleanParam(schemaData, "listen_keyboard", bool2);
        this.LJJIIJ = new BooleanParam(schemaData, "mask_close_until_loaded", bool2);
        this.LJJIIJZLJL = new UIColorParam(schemaData, "mask_color", null);
        this.LJJIIZ = new UIColorParam(schemaData, "nav_bar_color", null);
        this.LJJIIZI = new StringParam(schemaData, "origin_container_id", null);
        this.LJJIJ = new IntegerParam(schemaData, "peek_down_close_threshold", null);
        PopupType popupType = PopupType.CENTER;
        this.LJJIJIIJI = new C1540080q4R(schemaData, "popup_enter_type", popupType);
        this.LJJIJIIJIL = new DoubleParam(schemaData, "resize_duration", Double.valueOf(0.3d));
        new BooleanParam(schemaData, "show_on_success", bool2);
        this.LJJIJIL = new StringParam(schemaData, MiPushMessage.KEY_TITLE, null);
        this.LJJIJL = new UIColorParam(schemaData, "title_color", null);
        this.LJJIJLIJ = new IntegerParam(schemaData, "touch_limit", 0);
        final PopupTriggerType popupTriggerType = PopupTriggerType.FINISH;
        this.LJJIL = new Param<PopupTriggerType>(schemaData, popupTriggerType) { // from class: X.0q4Q
            @Override // com.bytedance.ies.bullet.service.schema.IParam
            public final String valueToString() {
                PopupTriggerType value = getValue();
                if (value != null) {
                    return value.getValue();
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.sdk.param.Param
            public final /* bridge */ /* synthetic */ PopupTriggerType stringToValue(String str) {
                return LIZ(str);
            }

            public static PopupTriggerType LIZ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                for (PopupTriggerType popupTriggerType2 : PopupTriggerType.values()) {
                    if (Intrinsics.areEqual(string, popupTriggerType2.getValue())) {
                        return popupTriggerType2;
                    }
                }
                return null;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.bullet.service.sdk.param.PopupTriggerType, java.lang.Object] */
            @Override // com.bytedance.ies.bullet.service.sdk.param.Param
            public final PopupTriggerType objectToValue(Object value) {
                Integer num;
                PopupTriggerType popupTriggerTypeLIZ;
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Integer) || (num = (Integer) value) == null || (popupTriggerTypeLIZ = LIZ(String.valueOf(num.intValue()))) == null) {
                    return super.objectToValue(value);
                }
                return popupTriggerTypeLIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
                Intrinsics.checkNotNullParameter(schemaData, "data");
                initWithData(schemaData, "trigger_origin", popupTriggerType);
            }
        };
        this.LJJIZ = new C1540080q4R(schemaData, "type", popupType);
        this.LJJJ = new BooleanParam(schemaData, "use_screen_height", bool2);
        this.LJJJI = new PercentParam(schemaData, "width_percent", null);
        this.LJJJIL = new BooleanParam(schemaData, "ignore_keyboard_padding", bool2);
        this.LJJJJ = new DoubleParam(schemaData, "drag_upping_space", null);
        this.LJJJJI = new PercentParam(schemaData, "drag_upping_space_percent", null);
        this.LJJJJIZL = new BooleanParam(schemaData, "drag_upping_with_statusbar", bool2);
        this.LJJJJJ = new BooleanParam(schemaData, "compat_lynx_foldview", bool2);
        this.LJJJJJL = new BooleanParam(schemaData, "radius_use_dp", bool2);
        this.LJJJJL = new BooleanParam(schemaData, "hide_status_bar", bool2);
    }
}
