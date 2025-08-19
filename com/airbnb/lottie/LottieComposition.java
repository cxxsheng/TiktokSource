package com.airbnb.lottie;

import X.C1903990zXO;
import X.C2367561HfL;
import X.C2367611HfQ;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.JsonReader;
import androidx.collection.RenamedLongSparseArray;
import androidx.collection.RenamedSparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class LottieComposition {
    public Rect bounds;
    public RenamedSparseArrayCompat<C2367561HfL> characters;
    public float endFrame;
    public Map<String, C2367611HfQ> fonts;
    public float frameRate;
    public Map<String, LottieImageAsset> images;
    public boolean isBitmapReady;
    public RenamedLongSparseArray<Layer> layerMap;
    public List<Layer> layers;
    public boolean needPolyfill;
    public String nm;
    public Map<String, List<Layer>> precomps;
    public float startFrame;
    public final PerformanceTracker performanceTracker = new PerformanceTracker();
    public final HashSet<String> warnings = new HashSet<>();
    public String errorReportResId = "";

    public Rect getBounds() {
        return this.bounds;
    }

    public RenamedSparseArrayCompat<C2367561HfL> getCharacters() {
        return this.characters;
    }

    public float getEndFrame() {
        return this.endFrame;
    }

    public Map<String, C2367611HfQ> getFonts() {
        return this.fonts;
    }

    public float getFrameRate() {
        return this.frameRate;
    }

    public Map<String, LottieImageAsset> getImages() {
        return this.images;
    }

    public List<Layer> getLayers() {
        return this.layers;
    }

    public String getNM() {
        return this.nm;
    }

    public PerformanceTracker getPerformanceTracker() {
        return this.performanceTracker;
    }

    public float getStartFrame() {
        return this.startFrame;
    }

    public boolean isBitmapReady() {
        return this.isBitmapReady;
    }

    public boolean isNeedPolyfill() {
        return this.needPolyfill;
    }

    public float getDurationFrames() {
        return this.endFrame - this.startFrame;
    }

    public float getDuration() {
        return (long) ((getDurationFrames() / this.frameRate) * 1000.0f);
    }

    public boolean hasImages() {
        return !this.images.isEmpty();
    }

    public ArrayList<String> getWarnings() {
        HashSet<String> hashSet = this.warnings;
        return new ArrayList<>(Arrays.asList(hashSet.toArray(new String[hashSet.size()])));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.layers.iterator();
        while (it.hasNext()) {
            sb.append(it.next().LIZ("\t"));
        }
        return sb.toString();
    }

    public void setBitmapReady(boolean z) {
        this.isBitmapReady = z;
    }

    public void setNM(String str) {
        this.nm = str;
    }

    public void setNeedPolyfill(boolean z) {
        this.needPolyfill = z;
    }

    public void addWarning(String str) {
        this.warnings.add(str);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.performanceTracker.setEnabled(z);
    }

    public static class Factory {
        public static LottieComposition fromInputStreamSync(InputStream inputStream) {
            return LottieCompositionFactory.fromJsonInputStreamSync(inputStream, null).getValue();
        }

        public static LottieComposition fromJsonSync(String str) {
            return LottieCompositionFactory.fromJsonStringSync(str, null).getValue();
        }

        public static LottieComposition fromJsonSync(JsonReader jsonReader) {
            return LottieCompositionFactory.fromJsonReaderSync(jsonReader, null).getValue();
        }

        public static LottieComposition fromFileSync(Context context, String str) {
            return LottieCompositionFactory.fromAssetSync(context, str).getValue();
        }

        public static Cancellable fromInputStream(InputStream inputStream, OnCompositionLoadedListener onCompositionLoadedListener) {
            C1903990zXO c1903990zXO = new C1903990zXO(onCompositionLoadedListener);
            LottieCompositionFactory.fromJsonInputStream(inputStream, null).addListener(c1903990zXO);
            return c1903990zXO;
        }

        public static Cancellable fromJsonReader(JsonReader jsonReader, OnCompositionLoadedListener onCompositionLoadedListener) {
            C1903990zXO c1903990zXO = new C1903990zXO(onCompositionLoadedListener);
            LottieCompositionFactory.fromJsonReader(jsonReader, null).addListener(c1903990zXO);
            return c1903990zXO;
        }

        public static Cancellable fromJsonString(String str, OnCompositionLoadedListener onCompositionLoadedListener) {
            C1903990zXO c1903990zXO = new C1903990zXO(onCompositionLoadedListener);
            LottieCompositionFactory.fromJsonString(str, null).addListener(c1903990zXO);
            return c1903990zXO;
        }

        public static LottieComposition fromInputStreamSync(InputStream inputStream, boolean z) {
            return LottieCompositionFactory.fromJsonInputStreamSync(inputStream, null).getValue();
        }

        public static LottieComposition fromJsonSync(Resources resources, JSONObject jSONObject) {
            return LottieCompositionFactory.fromJsonSync(jSONObject, null).getValue();
        }

        public static Cancellable fromAssetFileName(Context context, String str, OnCompositionLoadedListener onCompositionLoadedListener) {
            C1903990zXO c1903990zXO = new C1903990zXO(onCompositionLoadedListener);
            LottieCompositionFactory.fromAsset(context, str).addListener(c1903990zXO);
            return c1903990zXO;
        }

        public static Cancellable fromRawFile(Context context, int i, OnCompositionLoadedListener onCompositionLoadedListener) {
            C1903990zXO c1903990zXO = new C1903990zXO(onCompositionLoadedListener);
            LottieCompositionFactory.fromRawRes(context, i).addListener(c1903990zXO);
            return c1903990zXO;
        }
    }

    public List<Layer> getPrecomps(String str) {
        return this.precomps.get(str);
    }

    public Layer layerModelForId(long j) {
        return this.layerMap.get(j);
    }

    public void init(Rect rect, float f, float f2, float f3, List<Layer> list, RenamedLongSparseArray<Layer> renamedLongSparseArray, Map<String, List<Layer>> map, Map<String, LottieImageAsset> map2, RenamedSparseArrayCompat<C2367561HfL> renamedSparseArrayCompat, Map<String, C2367611HfQ> map3) {
        this.bounds = rect;
        this.startFrame = f;
        this.endFrame = f2;
        this.frameRate = f3;
        this.layers = list;
        this.layerMap = renamedLongSparseArray;
        this.precomps = map;
        this.images = map2;
        this.characters = renamedSparseArrayCompat;
        this.fonts = map3;
    }
}
