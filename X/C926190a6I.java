package X;

import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;

/* renamed from: X.0a6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926190a6I implements IPreviewSyncDataType {
    public final /* synthetic */ String a;

    @Override // com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType
    public final Class<?> getDataClass() {
        return Object.class;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType
    public final String getSyncKey() {
        return this.a;
    }

    public C926190a6I(String str) {
        this.a = str;
    }
}
