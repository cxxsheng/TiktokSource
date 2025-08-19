package androidx.core.view;

import X.C1CMY;
import X.C2233291CMi;
import X.C2233311CMk;
import X.InterfaceC2233331CMm;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.util.Pair;
import androidx.core.util.Predicate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public final class ContentInfoCompat {
    public final InterfaceC2233331CMm LIZ;

    public static final class Builder {
        public final C1CMY LIZ;

        public ContentInfoCompat build() {
            return this.LIZ.build();
        }

        public Builder setClip(ClipData clipData) {
            this.LIZ.LIZIZ(clipData);
            return this;
        }

        public Builder(ContentInfoCompat contentInfoCompat) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.LIZ = new C2233311CMk(contentInfoCompat);
            } else {
                this.LIZ = new C2233291CMi(contentInfoCompat);
            }
        }

        public Builder(ClipData clipData, int i) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.LIZ = new C2233311CMk(clipData, i);
            } else {
                this.LIZ = new C2233291CMi(clipData, i);
            }
        }
    }

    public ClipData getClip() {
        return this.LIZ.LIZIZ();
    }

    public int getSource() {
        return this.LIZ.getSource();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    public ContentInfoCompat(InterfaceC2233331CMm interfaceC2233331CMm) {
        this.LIZ = interfaceC2233331CMm;
    }

    public Pair<ContentInfoCompat, ContentInfoCompat> partition(Predicate<ClipData.Item> predicate) {
        Pair pairCreate;
        ContentInfoCompat contentInfoCompat;
        ClipData clipDataLIZIZ = this.LIZ.LIZIZ();
        ContentInfoCompat contentInfoCompat2 = null;
        if (clipDataLIZIZ.getItemCount() == 1) {
            if (predicate.test(clipDataLIZIZ.getItemAt(0))) {
                contentInfoCompat = this;
            } else {
                contentInfoCompat = null;
                contentInfoCompat2 = this;
            }
            return Pair.create(contentInfoCompat, contentInfoCompat2);
        }
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i = 0; i < clipDataLIZIZ.getItemCount(); i++) {
            ClipData.Item itemAt = clipDataLIZIZ.getItemAt(i);
            if (predicate.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        if (arrayList == null) {
            pairCreate = Pair.create(null, clipDataLIZIZ);
        } else if (arrayList2 == null) {
            pairCreate = Pair.create(clipDataLIZIZ, null);
        } else {
            pairCreate = Pair.create(buildClipData(clipDataLIZIZ.getDescription(), arrayList), buildClipData(clipDataLIZIZ.getDescription(), arrayList2));
        }
        if (pairCreate.first == null) {
            return Pair.create(null, this);
        }
        if (pairCreate.second == null) {
            return Pair.create(this, null);
        }
        Builder builder = new Builder(this);
        builder.setClip((ClipData) pairCreate.first);
        ContentInfoCompat contentInfoCompatBuild = builder.build();
        Builder builder2 = new Builder(this);
        builder2.setClip((ClipData) pairCreate.second);
        return Pair.create(contentInfoCompatBuild, builder2.build());
    }

    public static ClipData buildClipData(ClipDescription clipDescription, List<ClipData.Item> list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), list.get(0));
        for (int i = 1; i < list.size(); i++) {
            clipData.addItem(list.get(i));
        }
        return clipData;
    }
}
