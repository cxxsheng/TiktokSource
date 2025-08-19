package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332430kfW implements InterfaceC1332450kfY<MusicDetailActivityData> {
    @JvmStatic
    public static C1338700kpd LIZIZ(String fromWhereDoc) {
        Intrinsics.checkNotNullParameter(fromWhereDoc, "fromWhereDoc");
        return new C1338700kpd(fromWhereDoc);
    }

    @Override // X.InterfaceC1332450kfY
    public final MusicDetailActivityData LIZ(Bundle bundle) {
        MusicDetailActivityData musicDetailActivityData = new MusicDetailActivityData();
        musicDetailActivityData.bindData(bundle);
        return musicDetailActivityData;
    }
}
