package com.bytedance.android.live.room.api.messagewindow.schedule;

import X.AbstractC1625210sHk;
import X.AbstractC1625780sIf;
import X.C1625200sHj;
import X.InterfaceC1625070sHW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public class ScheduleParams<Window extends InterfaceC1625070sHW> {
    public Window LIZJ;
    public AbstractC1625780sIf LIZ = new AbstractC1625780sIf() { // from class: X.0sIz
    };
    public Enqueue LIZIZ = Enqueue.Tail;
    public AbstractC1625210sHk LIZLLL = new C1625200sHj();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Enqueue {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Enqueue[] $VALUES;
        public static final Enqueue Head;
        public static final Enqueue Immediately;
        public static final Enqueue Tail;

        public static EnumEntries<Enqueue> getEntries() {
            return $ENTRIES;
        }

        public static Enqueue[] values() {
            return (Enqueue[]) $VALUES.clone();
        }

        static {
            Enqueue enqueue = new Enqueue("Tail", 0);
            Tail = enqueue;
            Enqueue enqueue2 = new Enqueue("Head", 1);
            Head = enqueue2;
            Enqueue enqueue3 = new Enqueue("Immediately", 2);
            Immediately = enqueue3;
            Enqueue[] enqueueArr = {enqueue, enqueue2, enqueue3};
            $VALUES = enqueueArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enqueueArr);
        }

        public static Enqueue valueOf(String str) {
            return (Enqueue) Enum.valueOf(Enqueue.class, str);
        }

        public Enqueue(String str, int i) {
        }
    }
}
