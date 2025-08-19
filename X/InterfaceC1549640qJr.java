package X;

import android.app.Activity;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.ss.android.ugc.aweme.ad.container.api.business.Business;

/* renamed from: X.0qJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1549640qJr {
    <T extends Business> T get(Class<T> cls);

    Activity getActivity();

    C1548480qHz getExtraParams();

    ISchemaModel getKitModel();

    ISchemaData getSchemaData();

    void onEvent(String str, Object obj);
}
