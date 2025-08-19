package X;

import com.bytedance.im.core.internal.db.base.IMDBHelper;
import com.bytedance.im.core.internal.db.kv.KVDBHelper;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import kotlin.jvm.functions.Function0;

/* renamed from: X.14sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20443714sK implements Function0 {
    public final /* synthetic */ IMDBHelper a;

    public /* synthetic */ C20443714sK(IMDBHelper iMDBHelper) {
        this.a = iMDBHelper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IMDBHelper iMDBHelper = this.a;
        iMDBHelper.getClass();
        return ((BaseIMDBHelper) iMDBHelper.getInstance(KVDBHelper.class)).LLJLLL(true);
    }
}
