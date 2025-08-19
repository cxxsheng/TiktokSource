package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.dataplatform.ExperimentEntity;
import com.bytedance.dataplatform.ISerializationService;
import com.bytedance.dataplatform.ISettings;
import java.lang.reflect.Type;
import java.util.Set;

/* renamed from: X.05Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public interface InterfaceC1415205Zb {
    void add(String str, Set<ExperimentEntity> set);

    void enableExperimentPanel(boolean z);

    <T> T getPanalValue(String str, Type type);

    void init(Application application, ISettings iSettings, ISerializationService iSerializationService, C1270520j3f c1270520j3f);

    void show(Context context);
}
