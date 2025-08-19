package Y;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.functions.Consumer;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class AConsumerS0S3400000_41 implements Consumer {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;

    public static final void accept$0(AConsumerS0S3400000_41 aConsumerS0S3400000_41, Object obj) throws NumberFormatException {
        ((RoomActionHandler) aConsumerS0S3400000_41.l3).lambda$enterRoomAsyncForUserNewInner$19(aConsumerS0S3400000_41.s0, (Uri) aConsumerS0S3400000_41.l4, (Context) aConsumerS0S3400000_41.l5, (RoomSchemaMode) aConsumerS0S3400000_41.l6, aConsumerS0S3400000_41.s1, aConsumerS0S3400000_41.s2, (Room) obj);
    }

    public static final void accept$1(AConsumerS0S3400000_41 aConsumerS0S3400000_41, Object obj) throws JSONException, NumberFormatException {
        ((RoomActionHandler) aConsumerS0S3400000_41.l3).lambda$enterRoomAsyncForUserNewInner$20(aConsumerS0S3400000_41.s0, (Uri) aConsumerS0S3400000_41.l4, (Context) aConsumerS0S3400000_41.l5, (RoomSchemaMode) aConsumerS0S3400000_41.l6, aConsumerS0S3400000_41.s1, aConsumerS0S3400000_41.s2, (Throwable) obj);
    }

    public static final void accept$2(AConsumerS0S3400000_41 aConsumerS0S3400000_41, Object obj) {
        ((RoomActionHandler) aConsumerS0S3400000_41.l3).lambda$enterRoomAsyncForUserNew$14(aConsumerS0S3400000_41.s0, (Uri) aConsumerS0S3400000_41.l4, (Context) aConsumerS0S3400000_41.l5, (RoomSchemaMode) aConsumerS0S3400000_41.l6, aConsumerS0S3400000_41.s1, aConsumerS0S3400000_41.s2, (Room) obj);
    }

    public static final void accept$3(AConsumerS0S3400000_41 aConsumerS0S3400000_41, Object obj) {
        ((RoomActionHandler) aConsumerS0S3400000_41.l3).lambda$enterRoomAsyncForUserNew$15(aConsumerS0S3400000_41.s0, (Uri) aConsumerS0S3400000_41.l4, (Context) aConsumerS0S3400000_41.l5, (RoomSchemaMode) aConsumerS0S3400000_41.l6, aConsumerS0S3400000_41.s1, aConsumerS0S3400000_41.s2, (Throwable) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException, NumberFormatException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public AConsumerS0S3400000_41(RoomActionHandler roomActionHandler, String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3, int i) {
        this.$t = i;
        this.l3 = roomActionHandler;
        this.s0 = str;
        this.l4 = uri;
        this.l5 = context;
        this.l6 = roomSchemaMode;
        this.s1 = str2;
        this.s2 = str3;
    }
}
