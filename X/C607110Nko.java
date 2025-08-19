package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Nko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607110Nko implements InterfaceC607160Nkt {
    public Long a;
    public Integer b;
    public String c = "";
    public String d;
    public String e;
    public String f;

    @Override // X.InterfaceC607160Nkt
    public final String getChildCategory() {
        return this.f;
    }

    @Override // X.InterfaceC607160Nkt
    public final Integer getSort() {
        return this.b;
    }

    @Override // X.InterfaceC607160Nkt
    public final Long getSortType() {
        return this.a;
    }

    @Override // X.InterfaceC607160Nkt
    public final String getTargetCategory() {
        return this.d;
    }

    @Override // X.InterfaceC607160Nkt
    public final String getTargetFilterType() {
        return this.c;
    }

    @Override // X.InterfaceC607160Nkt
    public final String getTargetSubCategory() {
        return this.e;
    }

    @Override // X.InterfaceC607160Nkt
    public final String getClickedProducts() {
        return CollectionsKt___CollectionsKt.joinToString$default(C606040Nj5.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }
}
