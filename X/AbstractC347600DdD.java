package X;

import com.bytedance.android.ec.core.apt.ActionType;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC347600DdD extends C0CSI {

    @SerializedName("type")
    public final ActionType LIZIZ;

    public abstract String LIZ();

    public abstract String LIZIZ();

    public final ActionType LIZJ() {
        return this.LIZIZ;
    }

    public AbstractC347600DdD() {
        this(ActionType.Empty);
    }

    public AbstractC347600DdD(ActionType actionType) {
        this.LIZIZ = actionType;
    }
}
