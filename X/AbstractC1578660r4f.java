package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1578660r4f implements InterfaceC1578860r4z {
    @Override // X.InterfaceC1578860r4z
    public final void Bb(long j, Throwable th) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void L1(long j) {
    }

    public abstract void LIZ(InterfaceC1579180r5V interfaceC1579180r5V, boolean z);

    public abstract void LIZIZ(long j);

    public void LIZJ(InterfaceC1579180r5V newChatChannel) {
        Intrinsics.checkNotNullParameter(newChatChannel, "newChatChannel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void M4(long j, long j2, Long l, Long l2, Throwable th) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void Mb() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void P6() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void u2() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void D1(long j) {
        LIZIZ(j);
    }

    @Override // X.InterfaceC1578860r4z
    public final void V8(long j) {
        LIZIZ(j);
    }

    @Override // X.InterfaceC1578860r4z
    public final void h0(long j) {
        LIZIZ(j);
    }

    @Override // X.InterfaceC1578860r4z
    public final void Dg(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZ(channel, false);
    }

    @Override // X.InterfaceC1578860r4z
    public final void F0(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZ(channel, true);
    }

    @Override // X.InterfaceC1578860r4z
    public final void af(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZJ(channel);
    }

    @Override // X.InterfaceC1578860r4z
    public final void f3(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZJ(channel);
    }

    @Override // X.InterfaceC1578860r4z
    public final void i6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZ(channel, true);
    }

    @Override // X.InterfaceC1578860r4z
    public final void p6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZ(channel, false);
    }

    @Override // X.InterfaceC1578860r4z
    public final void S9(List<? extends InterfaceC1579180r5V> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        Iterator<T> it = channels.iterator();
        while (it.hasNext()) {
            LIZ((InterfaceC1579180r5V) it.next(), false);
        }
    }

    @Override // X.InterfaceC1578860r4z
    public void Vf(InterfaceC1579180r5V channel, int i) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void Ab(long j, C1578890r52 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LIZIZ(j);
    }

    @Override // X.InterfaceC1578860r4z
    public final void F1(long j, C1578880r51 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LIZIZ(j);
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vc(InterfaceC1579180r5V channel, C1579400r5r c1579400r5r) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZ(channel, true);
    }
}
