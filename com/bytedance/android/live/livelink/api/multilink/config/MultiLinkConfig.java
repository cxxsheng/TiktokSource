package com.bytedance.android.live.livelink.api.multilink.config;

import X.C0CLA;
import X.C0CLU;
import X.C0CLW;
import X.C0CLX;
import X.C0CM2;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkConfig {
    public final boolean LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public LinkSource LIZLLL;
    public boolean LJ;
    public int LJFF;
    public String LJI;
    public int LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public final CopyOnWriteArraySet<C0CLW> LJIIJJI;
    public final CopyOnWriteArraySet<C0CLX> LJIIL;
    public final CopyOnWriteArraySet<C0CLU> LJIILIIL;
    public C0CM2 LJIILJJIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkSource[] $VALUES;
        public static final LinkSource APPLY;
        public static final LinkSource JOIN;
        public static final LinkSource NONE;
        public static final LinkSource REPLY;

        public static EnumEntries<LinkSource> getEntries() {
            return $ENTRIES;
        }

        public static LinkSource[] values() {
            return (LinkSource[]) $VALUES.clone();
        }

        static {
            LinkSource linkSource = new LinkSource("APPLY", 0);
            APPLY = linkSource;
            LinkSource linkSource2 = new LinkSource("REPLY", 1);
            REPLY = linkSource2;
            LinkSource linkSource3 = new LinkSource("JOIN", 2);
            JOIN = linkSource3;
            LinkSource linkSource4 = new LinkSource("NONE", 3);
            NONE = linkSource4;
            LinkSource[] linkSourceArr = {linkSource, linkSource2, linkSource3, linkSource4};
            $VALUES = linkSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkSourceArr);
        }

        public static LinkSource valueOf(String str) {
            return (LinkSource) Enum.valueOf(LinkSource.class, str);
        }

        public LinkSource(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linkSource ");
        sb.append(this.LIZLLL.ordinal());
        sb.append(", roomId ");
        sb.append(this.LIZIZ);
        sb.append(", anchorId ");
        sb.append(this.LIZJ);
        sb.append(",linkMicScene ");
        sb.append(this.LJFF);
        sb.append(",needCheckLinkPermission ");
        sb.append(this.LJ);
        sb.append(",linkType ");
        sb.append(this.LJII);
        sb.append(", replyType ");
        sb.append(this.LJIIJ);
        sb.append(" , replyToUser ");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C0CLA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<C0CLU> it = this.LJIILIIL.iterator();
        while (it.hasNext()) {
            C0CLU next = it.next();
            if (Intrinsics.areEqual(next.LIZ, listener)) {
                if (next != null) {
                    this.LJIILIIL.remove(next);
                    return;
                }
                return;
            }
        }
    }

    public final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reason ");
        sb.append(reason);
        LinkMonitor.LIZ("MultiLinkConfig", "resetConfig", StringBuilderCache.release(sb), null, null, false, 120);
        this.LIZLLL = LinkSource.NONE;
        this.LJIIJ = ReplyType.None.ordinal();
        this.LJFF = 0;
        Iterator<C0CLU> it = this.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CLU next = it.next();
            if (!next.LIZIZ) {
                this.LJIILIIL.remove(next);
            }
        }
        Iterator<C0CLX> it2 = this.LJIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C0CLX next2 = it2.next();
            if (!next2.LIZIZ) {
                this.LJIIL.remove(next2);
            }
        }
        Iterator<C0CLW> it3 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            C0CLW next3 = it3.next();
            if (!next3.LIZIZ) {
                this.LJIIJJI.remove(next3);
            }
        }
        this.LJIIIIZZ = "";
        this.LJI = "";
    }

    public MultiLinkConfig(boolean z, long j, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = anchorId;
        this.LIZLLL = LinkSource.NONE;
        this.LJ = true;
        this.LJI = "";
        this.LJII = 2;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = ReplyType.None.ordinal();
        this.LJIIJJI = new CopyOnWriteArraySet<>();
        this.LJIIL = new CopyOnWriteArraySet<>();
        this.LJIILIIL = new CopyOnWriteArraySet<>();
    }
}
