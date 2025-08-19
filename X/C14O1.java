package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;

/* renamed from: X.14O1, reason: invalid class name */
/* loaded from: classes37.dex */
public final /* synthetic */ class C14O1 implements InterfaceC952790anC {
    public final /* synthetic */ RoomActionHandler LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ Uri LIZLLL;
    public final /* synthetic */ Context LJ;
    public final /* synthetic */ RoomSchemaMode LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ String LJII;

    public /* synthetic */ C14O1(RoomActionHandler roomActionHandler, String str, String str2, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str3, String str4) {
        this.LIZ = roomActionHandler;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = uri;
        this.LJ = context;
        this.LJFF = roomSchemaMode;
        this.LJI = str3;
        this.LJII = str4;
    }

    public final void LIZ(C1407900mdF c1407900mdF) {
        this.LIZ.lambda$enterRoomAsyncForUserNew$17(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, c1407900mdF);
    }
}
