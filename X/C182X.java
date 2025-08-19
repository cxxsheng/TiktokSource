package X;

import android.content.Context;
import android.widget.BaseAdapter;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.182X, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182X extends BaseAdapter {
    public static final List<String> d;
    public final Context a;
    public final ArrayList<C182Z> b;
    public final List<Boolean> c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return d.size();
    }

    static {
        AnnouncementTimeHelper announcementTimeHelper = AnnouncementTimeHelper.LIZ;
        d = CollectionsKt__CollectionsKt.mutableListOf(announcementTimeHelper.getMONDAY(), announcementTimeHelper.getTUESDAY(), announcementTimeHelper.getWEDNESDAY(), announcementTimeHelper.getTHURSDAY(), announcementTimeHelper.getFRIDAY(), announcementTimeHelper.getSATURDAY(), announcementTimeHelper.getSUNDAY());
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        if (i >= 0 && i < getCount()) {
            return d.get(i);
        }
        return null;
    }

    public C182X(Context context, ArrayList arrayList) {
        C182Z next;
        this.a = context;
        this.b = arrayList;
        Boolean bool = Boolean.FALSE;
        List<Boolean> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(bool, bool, bool, bool, bool, bool, bool);
        this.c = listMutableListOf;
        if (listMutableListOf == null) {
            this.c = CollectionsKt__CollectionsKt.mutableListOf(bool, bool, bool, bool, bool, bool, bool);
        }
        int i = 0;
        for (Object dayStr : d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ArrayList<C182Z> arrayList2 = this.b;
            Intrinsics.checkNotNullParameter(dayStr, "dayStr");
            if (arrayList2 != null) {
                Iterator<C182Z> it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.LIZ.equals(dayStr)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C182Z c182z = next;
                if (c182z != null && c182z.LIZIZ) {
                    List<Boolean> list = this.c;
                    Intrinsics.checkNotNull(list);
                    list.set(i, Boolean.TRUE);
                }
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) throws java.lang.Throwable {
        /*
            r4 = this;
            android.content.Context r0 = r4.a
            r2 = 0
            if (r0 != 0) goto L6
            return r2
        L6:
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
            if (r3 == 0) goto L7a
            r1 = 2131572672(0x7f0d37c0, float:1.8771062E38)
            r0 = 0
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r1, r7, r0)
            if (r3 == 0) goto L7b
            r0 = 2131402656(0x7f0a9fa0, float:1.8426228E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131400499(0x7f0a9733, float:1.8421853E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
        L28:
            java.util.List<java.lang.String> r0 = X.C182X.d
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r1 == 0) goto L35
            r1.setText(r0)
        L35:
            java.util.List<java.lang.Boolean> r0 = r4.c
            java.lang.Object r0 = r0.get(r5)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L64
            if (r2 == 0) goto L51
            r1 = 2131231882(0x7f08048a, float:1.8079858E38)
            android.content.Context r0 = r4.a
            android.graphics.drawable.Drawable r0 = X.C1539540q3Z.LIZJ(r1, r0)
            r2.setImageDrawable(r0)
        L51:
            java.util.List<java.lang.Boolean> r1 = r4.c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.set(r5, r0)
        L58:
            if (r3 == 0) goto L63
            Y.ACListenerS2S0201000_3 r1 = new Y.ACListenerS2S0201000_3
            r0 = 1
            r1.<init>(r4, r5, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
        L63:
            return r3
        L64:
            if (r2 == 0) goto L72
            r1 = 2131231883(0x7f08048b, float:1.807986E38)
            android.content.Context r0 = r4.a
            android.graphics.drawable.Drawable r0 = X.C1539540q3Z.LIZJ(r1, r0)
            r2.setImageDrawable(r0)
        L72:
            java.util.List<java.lang.Boolean> r1 = r4.c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.set(r5, r0)
            goto L58
        L7a:
            r3 = r2
        L7b:
            r1 = r2
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C182X.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
