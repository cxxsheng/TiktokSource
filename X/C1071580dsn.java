package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1071580dsn<CardData> extends C1071310dsM {
    public final CardData d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071580dsn(ChainLifecycleOwner owner, C1068860doP pageData, CardData carddata) {
        super(owner, pageData);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.d = carddata;
    }
}
