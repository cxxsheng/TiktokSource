package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.livetab.api.ItemType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Czm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252831Czm {
    public final C2252851Czo LIZ;
    public final List<InterfaceC2252791Czi> LIZIZ;
    public final boolean LIZJ;

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTabItems(itemSize(");
        sb.append(((ArrayList) this.LIZIZ).size());
        sb.append("), hasMore(");
        sb.append(this.LIZJ);
        sb.append("), hasLive(");
        C2252841Czn c2252841CznLIZIZ = this.LIZ.LIZIZ();
        if (c2252841CznLIZIZ != null && c2252841CznLIZIZ.LIZJ() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2252831Czm(C2252851Czo response) {
        boolean zBooleanValue;
        List<C2252761Czf> listLIZIZ;
        String strLIZ;
        final Room roomLIZJ;
        String strLIZ2;
        Boolean boolLIZ;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        C2252841Czn c2252841CznLIZIZ = response.LIZIZ();
        if (c2252841CznLIZIZ != null && (boolLIZ = c2252841CznLIZIZ.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZJ = zBooleanValue;
        C2252841Czn c2252841CznLIZIZ2 = response.LIZIZ();
        if (c2252841CznLIZIZ2 != null && (roomLIZJ = c2252841CznLIZIZ2.LIZJ()) != null) {
            C2252861Czp c2252861CzpLIZ = response.LIZ();
            if (c2252861CzpLIZ != null) {
                strLIZ2 = c2252861CzpLIZ.LIZ();
            } else {
                strLIZ2 = null;
            }
            roomLIZJ.setRequestId(strLIZ2);
            arrayList.add(new InterfaceC2252791Czi(roomLIZJ) { // from class: X.1Czh
                public final Room LIZ;

                @Override // X.InterfaceC2252791Czi
                public final <T> T getItem() {
                    return (T) this.LIZ;
                }

                @Override // X.InterfaceC2252791Czi
                public final ItemType getType() {
                    return ItemType.Live;
                }

                {
                    Intrinsics.checkNotNullParameter(roomLIZJ, "room");
                    this.LIZ = roomLIZJ;
                }
            });
        }
        C2252841Czn c2252841CznLIZIZ3 = response.LIZIZ();
        if (c2252841CznLIZIZ3 != null && (listLIZIZ = c2252841CznLIZIZ3.LIZIZ()) != null) {
            for (final C2252761Czf c2252761Czf : listLIZIZ) {
                Episode episodeLIZJ = c2252761Czf.LIZJ();
                if (episodeLIZJ != null) {
                    C2252861Czp c2252861CzpLIZ2 = this.LIZ.LIZ();
                    if (c2252861CzpLIZ2 != null) {
                        strLIZ = c2252861CzpLIZ2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    episodeLIZJ.setRequestId(strLIZ);
                }
                this.LIZIZ.add(new InterfaceC2252791Czi(c2252761Czf) { // from class: X.1Czj
                    public final C2252761Czf LIZ;

                    @Override // X.InterfaceC2252791Czi
                    public final <T> T getItem() {
                        return (T) this.LIZ;
                    }

                    @Override // X.InterfaceC2252791Czi
                    public final ItemType getType() {
                        return ItemType.REPLAY;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c2252761Czf, "replayItem");
                        this.LIZ = c2252761Czf;
                    }
                });
            }
        }
    }
}
