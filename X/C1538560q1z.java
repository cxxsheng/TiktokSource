package X;

import com.bytedance.android.annie.business.ability.schema.model.AnnieXLiveCardModel;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1538560q1z extends AnnieXLiveCardModel {
    public BooleanParam LJFF;
    public BooleanParam LJI;
    public StringParam LJII;

    public final boolean LIZJ() {
        Boolean value;
        BooleanParam booleanParam = this.LJI;
        if (booleanParam != null && (value = booleanParam.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.annie.business.ability.schema.model.AnnieXLiveCardModel, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "forbid_right_back", bool);
        this.LJFF = new BooleanParam(schemaData, "enable_share", bool);
        this.LJI = new BooleanParam(schemaData, "show_float_live", bool);
        new BooleanParam(schemaData, "enable_card_cache", bool);
        new BooleanParam(schemaData, "close_position_right", Boolean.TRUE);
        this.LJII = new StringParam(schemaData, MiPushMessage.KEY_TITLE, null);
    }
}
