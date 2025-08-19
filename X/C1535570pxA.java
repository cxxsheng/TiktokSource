package X;

import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnType;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535570pxA implements ISchemaModel {
    public BooleanParam LIZ;
    public StringParam LIZIZ;
    public BooleanParam LIZJ;
    public BooleanParam LIZLLL;
    public UIColorParam LJ;
    public BooleanParam LJFF;
    public BooleanParam LJI;
    public C1538270q1W LJII;
    public UIColorParam LJIIIIZZ;
    public UIColorParam LJIIIZ;
    public C1535530px6 LJIIJ;
    public StringParam LJIIJJI;
    public UIColorParam LJIIL;
    public BooleanParam LJIILIIL;
    public BooleanParam LJIILJJIL;
    public BooleanParam LJIILL;
    public BooleanParam LJIILLIIL;
    public IntegerParam LJIIZILJ;
    public BooleanParam LJIJ;
    public BooleanParam LJIJI;

    public final BooleanParam LIZ() {
        BooleanParam booleanParam = this.LJFF;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("showCloseall");
        return null;
    }

    public final BooleanParam LIZIZ() {
        BooleanParam booleanParam = this.LJIILIIL;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transStatusBar");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Boolean bool = Boolean.FALSE;
        this.LJIJI = new BooleanParam(schemaData, "is_host_status_bar_light", bool);
        this.LIZ = new BooleanParam(schemaData, "disable_input_scroll", bool);
        this.LIZIZ = new StringParam(schemaData, "type", "");
        new BooleanParam(schemaData, "hide_back", bool);
        new BooleanParam(schemaData, "show_more_button", bool);
        new IntegerParam(schemaData, "title_bar_style", 0);
        this.LIZLLL = new BooleanParam(schemaData, "hide_status_bar", bool);
        StringParam stringParam = null;
        this.LJ = new UIColorParam(schemaData, "nav_bar_color", null);
        new C1540110q4U(schemaData, NavBtnType.NONE);
        this.LJFF = new BooleanParam(schemaData, "show_closeall", bool);
        this.LJI = new BooleanParam(schemaData, "show_close_always", bool);
        this.LJII = new C1538270q1W(schemaData);
        this.LJIIIIZZ = new UIColorParam(schemaData, "status_bar_bg_color", null);
        this.LJIIIZ = new UIColorParam(schemaData, "status_bar_color", null);
        this.LJIIJ = new C1535530px6(schemaData, "status_font_mode", StatusFontMode.DEFAULT);
        this.LJIIJJI = new StringParam(schemaData, MiPushMessage.KEY_TITLE, null);
        this.LJIIL = new UIColorParam(schemaData, "title_color", null);
        new BooleanParam(schemaData, "support_exchange_theme", bool);
        Boolean bool2 = Boolean.TRUE;
        new BooleanParam(schemaData, "is_adjust_pan", bool2);
        if (IConditionCallKt.enableAnnieXLiveTypeSchemaFieldFix()) {
            this.LIZJ = new BooleanParam(schemaData, "hide_nav_bar", bool);
            this.LJIILIIL = new BooleanParam(schemaData, "trans_status_bar", bool);
        } else {
            StringParam stringParam2 = this.LIZIZ;
            if (stringParam2 != null) {
                stringParam = stringParam2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("type");
            }
            if (Intrinsics.areEqual(stringParam.getValue(), "fullscreen")) {
                this.LIZJ = new BooleanParam(schemaData, "hide_nav_bar", bool);
                this.LJIILIIL = new BooleanParam(schemaData, "trans_status_bar", bool);
            } else {
                this.LIZJ = new BooleanParam(schemaData, "hide_nav_bar", bool2);
                this.LJIILIIL = new BooleanParam(schemaData, "trans_status_bar", bool);
            }
        }
        this.LJIILJJIL = new BooleanParam(schemaData, "should_full_screen", bool);
        this.LJIILL = new BooleanParam(schemaData, "show_back", bool);
        this.LJIILLIIL = new BooleanParam(schemaData, "enable_share", bool);
        this.LJIIZILJ = new IntegerParam(schemaData, "icon_theme", 0);
        this.LJIJ = new BooleanParam(schemaData, "close_position_right", bool2);
    }
}
