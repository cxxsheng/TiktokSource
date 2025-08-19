package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity.Loop;
import com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity.MusicBridgeDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Apc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195571Apc {

    @SerializedName("current_data")
    public MusicBridgeDataSource LIZ;

    @SerializedName("queue_list_data")
    public List<MusicBridgeDataSource> LIZIZ;

    @SerializedName("event_data")
    public Map<String, String> LIZJ;

    @SerializedName("options")
    public C2195681Apn LIZLLL;

    @SerializedName("queue_id")
    public String LJ;

    public final PlayMode LIZ() {
        PlayMode playMode = PlayMode.SEQUENCE;
        C2195681Apn c2195681Apn = this.LIZLLL;
        if (c2195681Apn != null) {
            String strLIZ = c2195681Apn.LIZ();
            if (Intrinsics.areEqual(strLIZ, Loop.SINGLE.getValue())) {
                return PlayMode.SINGLE_LOOP;
            }
            if (!Intrinsics.areEqual(strLIZ, Loop.LIST.getValue())) {
                return playMode;
            }
            return PlayMode.LIST_LOOP;
        }
        return playMode;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Apf] */
    public final C2195601Apf LIZIZ() {
        final String str = this.LJ;
        if (str == null) {
            str = "";
        }
        final ArrayList arrayList = new ArrayList();
        List<MusicBridgeDataSource> list = this.LIZIZ;
        if (list != null) {
            arrayList.addAll(list);
        }
        C2194581Ao1 c2194581Ao1 = this.LIZ;
        if (c2194581Ao1 == null && (c2194581Ao1 = (C2194581Ao1) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) == null) {
            return null;
        }
        if (arrayList.isEmpty()) {
            arrayList.add(c2194581Ao1);
        }
        Iterator it = arrayList.iterator();
        final int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C2194581Ao1) it.next()).getId(), c2194581Ao1.getId())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return new InterfaceC2195061Aon(str, arrayList, i) { // from class: X.1Apf
            public final String LIZ;
            public final List<C2194581Ao1> LIZIZ;
            public int LIZJ;
            public boolean LIZLLL;

            @Override // X.InterfaceC2195061Aon
            public final void LIZJ(PlayMode playMode) {
                Intrinsics.checkNotNullParameter(playMode, "playMode");
            }

            @Override // X.InterfaceC2195061Aon
            public final void release() {
            }

            @Override // X.InterfaceC2195061Aon
            public final List<C2194581Ao1> LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC2195061Aon
            public final int getCurrentIndex() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC2195061Aon
            public final boolean getHasMore() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC2195061Aon
            public final String getId() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2195061Aon
            public final void LIZ(int i2) {
                this.LIZJ = i2;
            }

            @Override // X.InterfaceC2195061Aon
            public final void setHasMore(boolean z) {
                this.LIZLLL = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(arrayList, "dataSet");
                this.LIZ = str;
                this.LIZIZ = arrayList;
                this.LIZJ = i;
            }
        };
    }
}
