package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051340dM9 {
    @JvmStatic
    public static final void LIZ(InterfaceC1051350dMA trackNode, C03B7 trackParams, String eventName) {
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        do {
            trackNode.nh(trackParams, eventName);
            trackNode = trackNode.SE();
        } while (trackNode != null);
        for (InterfaceC1051350dMA interfaceC1051350dMAReferrerTrackNode = trackNode.referrerTrackNode(); interfaceC1051350dMAReferrerTrackNode != null; interfaceC1051350dMAReferrerTrackNode = interfaceC1051350dMAReferrerTrackNode.referrerTrackNode()) {
            InterfaceC1051350dMA interfaceC1051350dMASE = interfaceC1051350dMAReferrerTrackNode;
            do {
                interfaceC1051350dMASE.nh(trackParams, eventName);
                interfaceC1051350dMASE = interfaceC1051350dMASE.SE();
            } while (interfaceC1051350dMASE != null);
        }
    }
}
