package X;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.1CEC, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CEC extends BaseAdapter implements Filterable, C1CEG {
    public C1CED g;
    public boolean b = true;
    public Cursor c = null;
    public boolean a = false;
    public int d = -1;
    public C1CEE e = new ContentObserver() { // from class: X.1CEE
        public AsyncContext _async_context;

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "CursorAdapter$ChangeObserver_<init>");
            super(transmitHandler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Cursor cursor;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C1CEC c1cec = this.LIZ;
                if (c1cec.b && (cursor = c1cec.c) != null && !cursor.isClosed()) {
                    c1cec.a = c1cec.c.requery();
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public C1CEF f = new DataSetObserver() { // from class: X.1CEF
        @Override // android.database.DataSetObserver
        public final void onChanged() {
            C1CEC c1cec = this.LIZ;
            c1cec.a = true;
            c1cec.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            C1CEC c1cec = this.LIZ;
            c1cec.a = false;
            c1cec.notifyDataSetInvalidated();
        }
    };

    public abstract void LIZIZ(View view, Cursor cursor);

    public abstract CharSequence LIZLLL(Cursor cursor);

    public abstract View LJ(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CED] */
    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.g == null) {
            this.g = new Filter(this) { // from class: X.1CED
                public final C1CEG LIZ;

                {
                    this.LIZ = this;
                }

                @Override // android.widget.Filter
                public final CharSequence convertResultToString(Object obj) {
                    return ((C1CEC) this.LIZ).LIZLLL((Cursor) obj);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
                @Override // android.widget.Filter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r5) {
                    /*
                        r4 = this;
                        X.1CEG r2 = r4.LIZ
                        X.1CE9 r2 = (X.C1CE9) r2
                        if (r5 != 0) goto L1a
                        java.lang.String r1 = ""
                    L8:
                        androidx.appcompat.widget.SearchView r0 = r2.k
                        int r0 = r0.getVisibility()
                        r3 = 0
                        if (r0 != 0) goto L2e
                        androidx.appcompat.widget.SearchView r0 = r2.k
                        int r0 = r0.getWindowVisibility()
                        if (r0 != 0) goto L2e
                        goto L22
                    L1a:
                        r2.getClass()
                        java.lang.String r1 = r5.toString()
                        goto L8
                    L22:
                        android.app.SearchableInfo r0 = r2.l     // Catch: java.lang.RuntimeException -> L2e
                        android.database.Cursor r2 = r2.LJIIJ(r0, r1)     // Catch: java.lang.RuntimeException -> L2e
                        if (r2 == 0) goto L2e
                        r2.getCount()     // Catch: java.lang.RuntimeException -> L2e
                        goto L2f
                    L2e:
                        r2 = r3
                    L2f:
                        android.widget.Filter$FilterResults r1 = new android.widget.Filter$FilterResults
                        r1.<init>()
                        if (r2 == 0) goto L3f
                        int r0 = r2.getCount()
                        r1.count = r0
                        r1.values = r2
                        return r1
                    L3f:
                        r0 = 0
                        r1.count = r0
                        r1.values = r3
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1CED.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
                }

                @Override // android.widget.Filter
                public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                    C1CEG c1ceg = this.LIZ;
                    Cursor cursor = ((C1CEC) c1ceg).c;
                    Object obj = filterResults.values;
                    if (obj != null && obj != cursor) {
                        ((C1CEC) c1ceg).LIZJ((Cursor) obj);
                    }
                }
            };
        }
        return this.g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null) {
            cursor.moveToPosition(i);
            return this.c;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CEE] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CEF] */
    public C1CEC(Context context) {
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.c.getLong(this.d);
    }

    public void LIZJ(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor != cursor2) {
            if (cursor2 != null) {
                C1CEE c1cee = this.e;
                if (c1cee != null) {
                    cursor2.unregisterContentObserver(c1cee);
                }
                C1CEF c1cef = this.f;
                if (c1cef != null) {
                    cursor2.unregisterDataSetObserver(c1cef);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                C1CEE c1cee2 = this.e;
                if (c1cee2 != null) {
                    cursor.registerContentObserver(c1cee2);
                }
                C1CEF c1cef2 = this.f;
                if (c1cef2 != null) {
                    cursor.registerDataSetObserver(c1cef2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
            if (cursor2 != null) {
                cursor2.close();
            }
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) throws Throwable {
        if (this.a) {
            this.c.moveToPosition(i);
            if (view == null) {
                C1CEB c1ceb = (C1CEB) this;
                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(c1ceb.j, c1ceb.i, viewGroup, false);
            }
            LIZIZ(view, this.c);
            return view;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.a) {
            if (this.c.moveToPosition(i)) {
                if (view == null) {
                    view = LJ(viewGroup);
                }
                LIZIZ(view, this.c);
                return view;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("couldn't move cursor to position ");
            sb.append(i);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }
}
