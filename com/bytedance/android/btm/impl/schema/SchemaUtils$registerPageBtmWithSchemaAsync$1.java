package com.bytedance.android.btm.impl.schema;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.ISchemaCallback;
import com.bytedance.android.btm.impl.RegisterBtmPageHelper;
import kotlin.jvm.internal.ALambdaS205S1100000_29;

/* loaded from: classes47.dex */
public final class SchemaUtils$registerPageBtmWithSchemaAsync$1 implements ISchemaCallback {
    public final /* synthetic */ Object LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;

    @Override // com.bytedance.android.btm.api.inner.ISchemaCallback
    public final void call(String str) {
        String name = this.LIZ.getClass().getName();
        Object obj = this.LIZ;
        if (obj instanceof View) {
            Object obj2 = SchemaUtils.LIZ;
            if (SchemaUtils.LIZJ("getPageBtmWithSchemaAsyncBy", str, "View", obj, this.LIZIZ, "")) {
                String str2 = RegisterBtmPageHelper.LIZ;
                RegisterBtmPageHelper.LIZIZ((View) this.LIZ, str, this.LIZJ);
                return;
            }
            return;
        }
        if (obj instanceof Fragment) {
            Object obj3 = SchemaUtils.LIZ;
            if (!SchemaUtils.LIZJ("getPageBtmWithSchemaAsyncBy", str, "Fragment", obj, this.LIZIZ, "V2")) {
                return;
            }
            String str3 = RegisterBtmPageHelper.LIZ;
            RegisterBtmPageHelper.LIZ(this.LIZ, str, this.LIZJ);
            return;
        }
        ALogger.INSTANCE.btmUtils("SchemaUtils_registerPageBtmWithSchemaAsync", false, new ALambdaS205S1100000_29(this, name, 1));
    }

    public SchemaUtils$registerPageBtmWithSchemaAsync$1(Object obj, String str, String str2, String str3) {
        this.LIZ = obj;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
