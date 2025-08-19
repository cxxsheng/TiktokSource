package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.MessageOrBuilder;

/* renamed from: X.1Ii4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394731Ii4 extends MessageOrBuilder {
    TombstoneProtos.HeapObject getHeap();

    InterfaceC2394691Ii0 getHeapOrBuilder();

    TombstoneProtos.MemoryError.LocationCase getLocationCase();

    TombstoneProtos.MemoryError.Tool getTool();

    int getToolValue();

    TombstoneProtos.MemoryError.Type getType();

    int getTypeValue();

    boolean hasHeap();
}
