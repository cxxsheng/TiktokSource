package X;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249370iVY implements TimonSystem {
    public static boolean LIZJ;
    public static boolean LJI;
    public static boolean LJII;
    public static final C440420H8r LJIIIIZZ;
    public static final C440420H8r LJIIIZ;
    public static final C440420H8r LJIIJ;
    public static final C440420H8r LJIIJJI;
    public static final C440420H8r LJIIL;
    public static final C440420H8r LJIILIIL;
    public static final C440420H8r LJIILJJIL;
    public static final C440420H8r LJIILL;
    public static final ConcurrentHashMap<ContentObserver, HashSet<ContentObserver>> LJIILLIIL;
    public static final Integer[] LIZ = {100600, 100601};
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static boolean LIZLLL = true;
    public static boolean LJ = true;
    public static boolean LJFF = true;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ContentObserverSystemV2";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0H8r] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0H8r] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0H8r] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0H8r] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0H8r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0H8r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0H8r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0H8r, java.lang.Object] */
    static {
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "MediaStore.Images.Media.EXTERNAL_CONTENT_URI");
        ?? r6 = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        LJIIIIZZ = r6;
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "MediaStore.Video.Media.EXTERNAL_CONTENT_URI");
        ?? r5 = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        LJIIIZ = r5;
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, "MediaStore.Audio.Media.EXTERNAL_CONTENT_URI");
        LJIIJ = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Images.Media.INTERNAL_CONTENT_URI, "MediaStore.Images.Media.INTERNAL_CONTENT_URI");
        ?? r4 = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        LJIIJJI = r4;
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Video.Media.INTERNAL_CONTENT_URI, "MediaStore.Video.Media.INTERNAL_CONTENT_URI");
        ?? r3 = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        LJIIL = r3;
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Audio.Media.INTERNAL_CONTENT_URI, "MediaStore.Audio.Media.INTERNAL_CONTENT_URI");
        LJIILIIL = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Files.getContentUri("external"), "MediaStore.Files.getContentUri(\"external\")");
        LJIILJJIL = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        Intrinsics.checkExpressionValueIsNotNull(MediaStore.Files.getContentUri("internal"), "MediaStore.Files.getContentUri(\"internal\")");
        LJIILL = new ContentObserver() { // from class: X.0H8r
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Collection<Uri> collection, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z, collection, i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().dispatchChange(z, uri);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z, Collection<Uri> collection, int i) {
                HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                if (hashSet != null) {
                    Iterator<ContentObserver> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ContentObserver next = it.next();
                        if (Build.VERSION.SDK_INT >= 30) {
                            next.dispatchChange(z, collection, i);
                        } else {
                            Iterator<T> it2 = collection.iterator();
                            while (it2.hasNext()) {
                                next.dispatchChange(z, (Uri) it2.next());
                            }
                        }
                    }
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    HashSet<ContentObserver> hashSet = C1249370iVY.LJIILLIIL.get(this);
                    if (hashSet != null) {
                        Iterator<ContentObserver> it = hashSet.iterator();
                        while (it.hasNext()) {
                            ContentObserver next = it.next();
                            if (Build.VERSION.SDK_INT >= 30) {
                                next.dispatchChange(z, uri, i);
                            } else {
                                next.dispatchChange(z, uri);
                            }
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        ConcurrentHashMap<ContentObserver, HashSet<ContentObserver>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put(r6, new HashSet());
        concurrentHashMap.put(r5, new HashSet());
        concurrentHashMap.put(r4, new HashSet());
        concurrentHashMap.put(r3, new HashSet());
        LJIILLIIL = concurrentHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0208, code lost:
    
        if (r2 != null) goto L110;
     */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r10) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1249370iVY.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
    }

    public C1249370iVY(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (LJI) {
            ConcurrentHashMap<ContentObserver, HashSet<ContentObserver>> concurrentHashMap = LJIILLIIL;
            concurrentHashMap.put(LJIIJ, new HashSet<>());
            concurrentHashMap.put(LJIILIIL, new HashSet<>());
        }
        if (LJII) {
            ConcurrentHashMap<ContentObserver, HashSet<ContentObserver>> concurrentHashMap2 = LJIILLIIL;
            concurrentHashMap2.put(LJIILJJIL, new HashSet<>());
            concurrentHashMap2.put(LJIILL, new HashSet<>());
        }
        LIZJ = z;
        LIZLLL = z2;
        LJ = z3;
        LJFF = z4;
        LJI = z5;
        LJII = z6;
    }
}
