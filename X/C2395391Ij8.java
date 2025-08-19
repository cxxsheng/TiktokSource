package X;

import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciDownloader;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.ArtistResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.LokiResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.MediaResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.UrlResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.ZipResourceProtocol;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ij8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2395391Ij8 {
    public static DAVResource LIZ(String resource, DavinciDownloader.DAVType davType) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(davType, "davType");
        switch (C2387711ISg.LIZ[davType.ordinal()]) {
            case 1:
                return new DAVResource(new LokiResourceProtocol(resource).toResourceId());
            case 2:
                return new DAVResource(new AlgorithmResourceProtocol(resource).toResourceId());
            case 3:
                return new DAVResource(new MediaResourceProtocol(resource).toResourceId());
            case 4:
                return new DAVResource(new ArtistResourceProtocol(resource).toResourceId());
            case 5:
                return new DAVResource(new UrlResourceProtocol(resource).toResourceId());
            case 6:
                return new DAVResource(new ZipResourceProtocol(resource).toResourceId());
            case 7:
                return new DAVResource(resource);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
