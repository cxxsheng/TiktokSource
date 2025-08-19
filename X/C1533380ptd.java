package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ptd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1533380ptd implements ISchemaModel {
    public UIColorParam LIZ;
    public UIColorParam LIZIZ;
    public UrlParam LIZJ;
    public UIColorParam LIZLLL;
    public UIColorParam LJ;
    public UIColorParam LJFF;
    public String LJI = "defaultSchema";

    public final UIColorParam LIZ() {
        UIColorParam uIColorParam = this.LIZ;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerBgColor");
        return null;
    }

    public final UIColorParam LIZIZ() {
        UIColorParam uIColorParam = this.LIZIZ;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingBgColor");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        try {
            String string = schemaData.getOriginUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "schemaData.originUrl.toString()");
            this.LJI = string;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.sd.mo.BDContainerModel", "initWithData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LIZ = new UIColorParam(schemaData, "container_bg_color", null);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "disable_builtin", bool);
        new BooleanParam(schemaData, "disable_offline", bool);
        new UrlParam(schemaData, "fallback_url");
        new BooleanParam(schemaData, "hide_loading", null);
        this.LIZIZ = new UIColorParam(schemaData, "loading_bg_color", null);
        this.LIZJ = new UrlParam(schemaData, "url");
        this.LIZLLL = new UIColorParam(schemaData, "content_bg_color", null);
        this.LJ = new UIColorParam(schemaData, "container_light_bg_color", null);
        this.LJFF = new UIColorParam(schemaData, "container_dark_bg_color", null);
    }
}
