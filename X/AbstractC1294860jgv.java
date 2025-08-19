package X;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1294860jgv {
    public boolean LIZ() {
        return true;
    }

    public abstract String LIZIZ();

    public Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract BaseCombineMode LIZLLL();

    public abstract void LJ(Lego.RequestTransaction requestTransaction);

    public abstract boolean LJFF(SettingCombineModel settingCombineModel);

    public SettingCombineModel LJI(SettingCombineModel settingModel) {
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        return settingModel;
    }
}
